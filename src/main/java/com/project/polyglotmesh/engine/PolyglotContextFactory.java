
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

        Context.Builder builder = Context.newBuilder(languageId)
                .allowAllAccess(false)
                .allowHostAccess(HostAccess.NONE)
                .allowHostClassLookup(className -> false)
                .allowIO(IOAccess.NONE)
                .allowCreateThread(false)
                .allowCreateProcess(false)
                .allowNativeAccess(false)
                .out(outputStream);

        // Enable Python polyglot bindings only for Python contexts.
        if ("python".equals(languageId)) {
            builder.allowPolyglotAccess(
                    PolyglotAccess.newBuilder()
                            .allowBindingsAccess("python")
                            .build()
            );
        }

        return builder.build();
    }
}
