
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.JavaScriptExecutor;
import com.project.polyglotmesh.engine.LanguageExecutor;
import com.project.polyglotmesh.engine.ExecutionResult;

public class HostAccessTest {

    public static void main(String[] args) {

        LanguageExecutor executor = new JavaScriptExecutor();

        System.out.println("Testing normal JavaScript execution:");

        ExecutionResult normalResult = executor.execute(
                "'Sandbox is working'"
        );

        System.out.println("Status: " + normalResult.getStatus());
        System.out.println("Result: " + normalResult.getOutput());

        System.out.println("\nTesting Java host access restriction:");

        ExecutionResult restrictedResult = executor.execute(
                "Java.type('java.lang.System').getProperty('user.home')"
        );

        if ("ERROR".equals(restrictedResult.getStatus())) {

            System.out.println(
                    "Expected: Java host access was restricted."
            );

            System.out.println("Error: " + restrictedResult.getError());

        } else {

            System.out.println(
                    "Unexpected: Java host access was available."
            );
        }
    }
}
