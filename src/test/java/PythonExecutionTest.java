
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.PythonExecutor;
import com.project.polyglotmesh.engine.ExecutionResult;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PythonExecutionTest {

    private final PythonExecutor pythonExecutor =
            new PythonExecutor();

    @Test
    void testSuccessfulExecution() {

        ExecutionResult result =
                pythonExecutor.execute(
                        "print('Hello PolyglotMesh Python');"
                );

        assertEquals("SUCCESS", result.getStatus());
        assertTrue(result.getOutput().contains(
                "Hello PolyglotMesh Python"
        ));
    }

    @Test
    void testErrorExecution() {

        ExecutionResult result =
                pythonExecutor.execute(
                        "print('Hello'\ninvalid syntax !!!"
                );

        assertEquals("ERROR", result.getStatus());
    }

    @Test
    void testTimeoutExecution() {

        ExecutionResult result =
                pythonExecutor.execute(
                        "while True:\n    pass"
                );

        assertEquals("TIMEOUT", result.getStatus());
    }
}
