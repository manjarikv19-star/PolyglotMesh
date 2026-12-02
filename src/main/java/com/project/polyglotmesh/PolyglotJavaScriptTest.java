
package com.project.polyglotmesh;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;

public class PolyglotJavaScriptTest {

    public static void main(String[] args) {

        try (Context context = Context.create("js")) {

            Value result = context.eval(
                    "js",
                    "'Hello from PolyglotMesh!'"
            );

            System.out.println("JavaScript Output: " + result.asString());

        } catch (Exception e) {
            System.out.println("Execution Error: " + e.getMessage());
        }
    }
}
