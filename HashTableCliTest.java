package task08;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class HashTableCliTest {
    private static String run(String input) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream out = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            new HashTableCli().run(new BufferedReader(new StringReader(input)), out);
        }
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    @Test
    void exampleFromStatement() throws IOException {
        String in = "5\nPUT apple red\nGET apple\nHAS pear\nREMOVE apple\nSIZE\n";
        assertEquals("OK\nred\nNO\nOK\n0\n", run(in));
    }

    @Test
    void notFoundAnswers() throws IOException {
        assertEquals("NOT FOUND\nNOT FOUND\nNO\n", run("3\nGET x\nREMOVE x\nHAS x\n"));
    }

    @Test
    void errorsAndProcessContinues() throws IOException {
        String in = "7\nPUT a\nPUT a b c\nBLAH\nGET\nSIZE 1\nput a b\nPUT a b\n";
        assertEquals("ERROR\nERROR\nERROR\nERROR\nERROR\nERROR\nOK\n", run(in));
    }

    @Test
    void updateKeepsSizeOne() throws IOException {
        assertEquals("OK\nOK\nnew\n1\n", run("4\nPUT k old\nPUT k new\nGET k\nSIZE\n"));
    }
}
