/*
 * Checks the output of the Ocean Fleet example for this use case.
 */

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private record Invocation(String output, String errors) {}

    private static Invocation invoke(String input, String... arguments) {
        // Capture the console streams and restore them even when the program throws.
        var oldInput = System.in;
        var oldOutput = System.out;
        var oldError = System.err;
        var output = new ByteArrayOutputStream();
        var errors = new ByteArrayOutputStream();
        try (var capturedOutput = new PrintStream(output, true, UTF_8);
             var capturedError = new PrintStream(errors, true, UTF_8)) {
            System.setIn(new ByteArrayInputStream(input.getBytes(UTF_8)));
            System.setOut(capturedOutput);
            System.setErr(capturedError);
            Main.main(arguments);
            return new Invocation(output.toString(UTF_8), errors.toString(UTF_8));
        } finally {
            System.setIn(oldInput);
            System.setOut(oldOutput);
            System.setErr(oldError);
        }
    }

    @Test
    void reportsTheRequestedId() {
        // Run the console entry point and check the expected output for this case.
        assertTrue(invoke("").output().contains("V002"));
    }

    @Test
    void showsTheMatchingName() {
        // Run the console entry point and check the expected output for this case.
        assertTrue(invoke("").output().contains("Ocean Star"));
    }

    @Test
    void formatsTheMatchedTypeAndSpeed() {
        // Run the console entry point and check the expected output for this case.
        assertTrue(invoke("").output().contains("| Tanker | 18.0 knots"));
    }

    @Test
    void emitsTheExpectedNumberOfLines() {
        // Count the report lines so missing or duplicated records are noticed.
        assertEquals(1L, invoke("").output().lines().count());
    }

    @Test
    void writesTheReportWithoutErrors() {
        // Check stderr independently of the formatted vessel report.
        assertEquals("", invoke("").errors());
    }
}
