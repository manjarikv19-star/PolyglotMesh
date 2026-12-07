
package com.project.polyglotmesh;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;

public class PolyglotPythonTest {

    public static void main(String[] args) {

        try (Context context = Context.create("python")) {

            Value result = context.eval(
                    "python",
                    "message = 'Hello from GraalPy!'\n" +
                            "print(message)\n" +
                            "message"
            );

            System.out.println("Python Output: " + result.asString());

        } catch (Exception e) {
            System.out.println("Execution Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
