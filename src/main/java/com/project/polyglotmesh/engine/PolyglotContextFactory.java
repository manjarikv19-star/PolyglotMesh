
package com.project.polyglotmesh.engine;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.HostAccess;
import org.graalvm.polyglot.PolyglotAccess;
import org.graalvm.polyglot.io.IOAccess;

import java.io.OutputStream;

public final class PolyglotContextFactory {

    private PolyglotContextFactory() {
        // Prevent object creation
    }

    public static Context createRestrictedContext(
            String languageId,
            OutputStream outputStream) {

        return Context.newBuilder(languageId)

                // Disable unrestricted access
                .allowAllAccess(false)

                // Restrict access to Java host objects
                .allowHostAccess(HostAccess.NONE)

                // Prevent Java class lookup
                .allowHostClassLookup(className -> false)

                // Allow Python to access explicitly shared polyglot bindings
                .allowPolyglotAccess(
                        PolyglotAccess.newBuilder()
                                .allowBindingsAccess("python")
                                .build()
                )

                // Restrict filesystem and network access
                .allowIO(IOAccess.NONE)

                // Prevent thread and process creation
                .allowCreateThread(false)
                .allowCreateProcess(false)

                // Disable native access
                .allowNativeAccess(false)

                // Capture program output
                .out(outputStream)

                .build();
    }
}
