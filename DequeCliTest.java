package task07;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class DequeCliTest {
    private static String runScript(String input) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream out = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            new DequeCli().run(new BufferedReader(new StringReader(input)), out);
        }
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    @Test
    void basicScenario() throws IOException {
        String input = String.join("\n",
                "EMPTY", "ADD_LAST 1", "ADD_LAST 2", "ADD_FIRST 0", "SIZE",
                "GET 0", "GET 2", "FIRST", "LAST", "REMOVE_FIRST", "REMOVE_LAST", "SIZE", "EMPTY", "EXIT", "");
        assertEquals("YES\n3\n0\n2\n0\n2\n0\n2\n1\nNO\n", runScript(input));
    }

    @Test
    void errorsDoNotChangeDeque() throws IOException {
        String input = String.join("\n",
                "REMOVE_FIRST", "FIRST", "LAST", "GET 0", "ADD_LAST", "ADD_LAST x", "ADD_LAST 1 2",
                "BLAH", "SIZE extra", "ADD_FIRST 7", "GET -1", "GET 1", "GET abc", "SIZE", "EXIT");
        assertEquals("ERROR\nERROR\nERROR\nERROR\nERROR\nERROR\nERROR\nERROR\nERROR\nERROR\nERROR\nERROR\n1\n",
                runScript(input));
    }

    @Test
    void caseInsensitiveAndExtraSpaces() throws IOException {
        assertEquals("5\n", runScript("  add_last    5  \n  Last \nexit\nSIZE\n"));
    }

    @Test
    void stopsAtExit() throws IOException {
        assertEquals("", runScript("EXIT\nSIZE\n"));
    }

    @Test
    void overflowAtCapacity() {
        DequeCli cli = new DequeCli();
        for (int i = 0; i < DequeCli.CAPACITY; i++) {
            assertEquals("", cli.execute("ADD_LAST " + i));
        }
        assertEquals("ERROR", cli.execute("ADD_LAST 1"));
        assertEquals("ERROR", cli.execute("ADD_FIRST 1"));
        assertEquals("1000", cli.execute("SIZE"));
        assertEquals("999", cli.execute("GET 999"));
        assertEquals("ERROR", cli.execute("GET 1000"));
    }
}
