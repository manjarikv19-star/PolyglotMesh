
package com.project.polyglotmesh.engine;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.PolyglotException;
import org.graalvm.polyglot.Value;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class PolyglotExecutionRunner {
    private static final ScheduledExecutorService SCHEDULER =
            Executors.newScheduledThreadPool(1);

    private static final long JAVASCRIPT_TIMEOUT_SECONDS = 2;
    private static final long PYTHON_TIMEOUT_SECONDS = 15;

    public static ExecutionResult execute(String languageId, String code) {

        long startTime = System.nanoTime();

        long timeoutSeconds = languageId.equals("python")
                ? PYTHON_TIMEOUT_SECONDS
                : JAVASCRIPT_TIMEOUT_SECONDS;

        ByteArrayOutputStream outputStream =
                new ByteArrayOutputStream();

        Context context =
                PolyglotContextFactory.createRestrictedContext(
                        languageId, outputStream);

        ScheduledExecutorService scheduler =
                Executors.newSingleThreadScheduledExecutor();

        AtomicBoolean timedOut = new AtomicBoolean(false);

        ScheduledFuture<?> timeoutTask = SCHEDULER.schedule(() -> {

            timedOut.set(true);

            try {
                context.close(true);
            } catch (RuntimeException ignored) {
                // Context may already be closed.
            }

        }, timeoutSeconds, TimeUnit.SECONDS);

        try {

            Value result = context.eval(languageId, code);

            String output = outputStream.toString(
                    StandardCharsets.UTF_8
            ).stripTrailing();

            // If no standard output was produced,
            // return the evaluation result when available.
            if (output.isEmpty()) {
                output = result.isNull()
                        ? ""
                        : result.isString()
                        ? result.asString()
                        : result.toString();
            }

            return new ExecutionResult(
                    languageId,
                    "SUCCESS",
                    output,
                    null,
                    elapsedTime(startTime)
            );

        } catch (PolyglotException e) {

            boolean timeout = timedOut.get();

            return new ExecutionResult(
                    languageId,
                    timeout ? "TIMEOUT" : "ERROR",
                    "",
                    timeout
                            ? "Execution timed out after "
                            + timeoutSeconds + " seconds."
                            : e.getMessage(),
                    elapsedTime(startTime)
            );

        } catch (RuntimeException e) {

            return new ExecutionResult(
                    languageId,
                    "ERROR",
                    "",
                    e.getMessage(),
                    elapsedTime(startTime)
            );

        } finally {

            timeoutTask.cancel(false);
            timeoutTask.cancel(false);

            try {
                context.close();
            } catch (RuntimeException ignored) {
                // Context may already be closed.
            }
        }
    }

    private static long elapsedTime(long startTime) {

        return TimeUnit.NANOSECONDS.toMillis(
                System.nanoTime() - startTime
        );
    }
}
