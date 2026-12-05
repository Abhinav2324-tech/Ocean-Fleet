/*
 * Runs the interactive vessel entry point with scripted input and checks the resulting report.
 */
package com.bridgelabz;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.*;

class UserInterfaceTest {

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
            UserInterface.main(arguments);
            return new Invocation(output.toString(UTF_8), errors.toString(UTF_8));
        } finally {
            System.setIn(oldInput);
            System.setOut(oldOutput);
            System.setErr(oldError);
        }
    }

    @Test
    void printsTheEntryPrompt() {
        // Run the console entry point and check the expected output for this case.
        assertTrue(invoke("2\nA:Sea King:18.0:Cargo\nB:Ocean Star:22.5:Tanker\nA\n").output().contains("Enter the number of vessels to be added"));
    }

    @Test
    void showsTheSearchedRecord() {
        // Run the console entry point and check the expected output for this case.
        assertTrue(invoke("2\nA:Sea King:18.0:Cargo\nB:Ocean Star:22.5:Tanker\nA\n").output().contains("A | Sea King | Cargo | 18.0 knots"));
    }

    @Test
    void findsTheFastestRecord() {
        // Run the console entry point and check the expected output for this case.
        assertTrue(invoke("2\nA:Sea King:18.0:Cargo\nB:Ocean Star:22.5:Tanker\nA\n").output().contains("B | Ocean Star | Tanker | 22.5 knots"));
    }

    @Test
    void reportsAnUnknownId() {
        // Run the console entry point and check the expected output for this case.
        assertTrue(invoke("0\nNONE\n").output().contains("Vessel Id NONE not found."));
    }

    @Test
    void leavesTheWinnersListEmptyWhenNoRecordsAreEntered() {
        // Run with zero vessels and check there are no report lines after the winners heading.
        assertTrue(invoke("0\nNONE\n").output().stripTrailing().endsWith("High performance vessels are"));
    }
}
