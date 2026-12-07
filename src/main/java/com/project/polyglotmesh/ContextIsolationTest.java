
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.JavaScriptExecutor;
import com.project.polyglotmesh.engine.LanguageExecutor;
import com.project.polyglotmesh.engine.ExecutionResult;

public class ContextIsolationTest {

    public static void main(String[] args) {

        LanguageExecutor executor = new JavaScriptExecutor();

        System.out.println("First Execution:");

        ExecutionResult firstResult = executor.execute(
                "var secret = 'First Execution Data'; secret"
        );

        System.out.println("Status: " + firstResult.getStatus());
        System.out.println("Output: " + firstResult.getOutput());

        System.out.println("\nSecond Execution:");

        ExecutionResult secondResult = executor.execute("secret");

        System.out.println("Status: " + secondResult.getStatus());
        System.out.println("Error: " + secondResult.getError());

        if ("ERROR".equals(secondResult.getStatus())) {
            System.out.println("Result: Variable is isolated.");
        }
    }
}
