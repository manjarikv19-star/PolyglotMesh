
import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;

public class PolyglotTest {

    public static void main(String[] args) {

        try (Context context = Context.create("js")) {

            // Execute JavaScript
            Value result = context.eval(
                    "js",
                    "10 + 20"
            );

            // Display result in Java
            System.out.println("JavaScript Result: " + result.asInt());
        }
    }
}
