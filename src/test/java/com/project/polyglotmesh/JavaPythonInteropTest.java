
package com.project.polyglotmesh;

import com.project.polyglotmesh.engine.PolyglotContextFactory;
import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;
import org.graalvm.polyglot.proxy.ProxyHashMap;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JavaPythonInteropTest {

    @Test
    void testJavaHashMapModifiedByPython() {

        Map<Object, Object> sharedData = new HashMap<>();

        sharedData.put("name", "PolyglotMesh");
        sharedData.put("status", "started");

        String updatedStatus;
        String updatedLanguage;

        try (Context context =
                     PolyglotContextFactory.createRestrictedContext(
                             "python",
                             new ByteArrayOutputStream())) {

            context.getPolyglotBindings().putMember(
                    "shared_data",
                    ProxyHashMap.from(sharedData)
            );

            context.eval("python", """
                    import polyglot

                    shared_data = polyglot.import_value("shared_data")

                    shared_data["status"] = "modified by Python"
                    shared_data["language"] = "Python"

                    print("Python modified Java HashMap successfully!")
                    """);

            Object statusValue = sharedData.get("status");
            Object languageValue = sharedData.get("language");

            updatedStatus = convertToString(statusValue);
            updatedLanguage = convertToString(languageValue);
        }

        assertEquals("modified by Python", updatedStatus);
        assertEquals("Python", updatedLanguage);

        System.out.println("Updated status: " + updatedStatus);
        System.out.println("Updated language: " + updatedLanguage);
        System.out.println("JAVA-PYTHON INTEROP TEST: PASSED");
    }

    private String convertToString(Object value) {

        if (value instanceof Value) {
            return ((Value) value).asString();
        }

        return String.valueOf(value);
    }
}
