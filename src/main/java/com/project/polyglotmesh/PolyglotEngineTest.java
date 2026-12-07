
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.*;

public class PolyglotEngineTest {

    public static void main(String[] args) {

        LanguageExecutor jsExecutor = new JavaScriptExecutor();
        LanguageExecutor pythonExecutor = new PythonExecutor();

        ExecutionResult jsResult = jsExecutor.execute(
                "'Hello from JavaScript through PolyglotMesh!'"
        );

        ExecutionResult pythonResult = pythonExecutor.execute(
                "message = 'Hello from Python through PolyglotMesh!'\n"
                        + "message"
        );

        System.out.println("JavaScript Status: " + jsResult.getStatus());
        System.out.println("JavaScript Output: " + jsResult.getOutput());
        System.out.println("JavaScript Time: "
                + jsResult.getExecutionTimeMs() + " ms");

        System.out.println();

        System.out.println("Python Status: " + pythonResult.getStatus());
        System.out.println("Python Output: " + pythonResult.getOutput());
        System.out.println("Python Time: "
                + pythonResult.getExecutionTimeMs() + " ms");
    }
}
