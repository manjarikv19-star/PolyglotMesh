
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.*;

public class ExecutionErrorTest {

    public static void main(String[] args) {

        LanguageExecutor jsExecutor = new JavaScriptExecutor();
        LanguageExecutor pythonExecutor = new PythonExecutor();

        System.out.println("Testing JavaScript error handling:");

        ExecutionResult jsResult = jsExecutor.execute(
                "undefinedFunction()"
        );

        System.out.println("Status: " + jsResult.getStatus());
        System.out.println("Error: " + jsResult.getError());

        System.out.println("\nTesting Python error handling:");

        ExecutionResult pythonResult = pythonExecutor.execute(
                "print(unknown_variable)"
        );

        System.out.println("Status: " + pythonResult.getStatus());
        System.out.println("Error: " + pythonResult.getError());
    }
}
