
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.JavaScriptExecutor;
import com.project.polyglotmesh.engine.PythonExecutor;
import com.project.polyglotmesh.engine.LanguageExecutor;

public class ExecutionTimeoutTest {

    public static void main(String[] args) {

        LanguageExecutor jsExecutor = new JavaScriptExecutor();
        LanguageExecutor pythonExecutor = new PythonExecutor();

        System.out.println("Testing JavaScript normal execution:");

        System.out.println(
                jsExecutor.execute("'JavaScript execution successful'")
        );

        System.out.println("\nTesting JavaScript timeout:");

        System.out.println(
                jsExecutor.execute("while (true) { }")
        );

        System.out.println("\nTesting Python normal execution:");

        System.out.println(
                pythonExecutor.execute("'Python execution successful'")
        );

        System.out.println("\nTesting Python timeout:");

        System.out.println(
                pythonExecutor.execute("while True:\n    pass")
        );
    }
}
