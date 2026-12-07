
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.PolyglotContextFactory;
import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.proxy.ProxyHashMap;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class JavaPythonInteropTest {

    @Test
    void testJavaHashMapModifiedByPython() {

        // Create a Java HashMap
        Map<Object, Object> sharedData = new HashMap<>();

        sharedData.put("name", "PolyglotMesh");
        sharedData.put("status", "started");

        // Create a restricted Python context
        try (Context context =
                     PolyglotContextFactory.createRestrictedContext(
                             "python",
                             new ByteArrayOutputStream())) {

            // Share the Java HashMap with Python
            context.getPolyglotBindings().putMember(
                    "shared_data",
                    ProxyHashMap.from(sharedData)
            );

            // Modify the Java HashMap directly from Python
            context.eval("python", """
                    shared_data["status"] = "modified by Python"
                    shared_data["language"] = "Python"

                    print("Python modified Java HashMap successfully!")
                    """);
        }

        // Verify modifications in Java
        assertEquals(
                "modified by Python",
                sharedData.get("status")
        );

        assertEquals(
                "Python",
                sharedData.get("language")
        );

        System.out.println("Java HashMap: " + sharedData);
        System.out.println("JAVA-PYTHON INTEROP TEST: PASSED");
    }
}
