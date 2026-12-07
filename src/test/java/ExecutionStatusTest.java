
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.JavaScriptExecutor;
import com.project.polyglotmesh.engine.ExecutionResult;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExecutionStatusTest {

    private final JavaScriptExecutor jsExecutor =
            new JavaScriptExecutor();

    @Test
    void testSuccessfulExecution() {

        ExecutionResult result =
                jsExecutor.execute("print('Hello PolyglotMesh');");

        assertEquals("SUCCESS", result.getStatus());

        System.out.println("SUCCESS TEST: " + result.getStatus());
    }

    @Test
    void testErrorExecution() {

        ExecutionResult result =
                jsExecutor.execute("invalid JavaScript code !!!");

        assertEquals("ERROR", result.getStatus());

        System.out.println("ERROR TEST: " + result.getStatus());
    }

    @Test
    void testTimeoutExecution() {

        ExecutionResult result =
                jsExecutor.execute("while (true) { }");

        assertEquals("TIMEOUT", result.getStatus());

        System.out.println("TIMEOUT TEST: " + result.getStatus());
    }
}
