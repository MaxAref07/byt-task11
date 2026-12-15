package ex2;

import org.junit.Test;

import java.io.IOException;
import java.io.StringReader;
import java.util.Properties;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class ConfigurationTest {

    @Test
    public void testGoodInput() throws IOException {
        String data = "interval = 10\nduration = 100\ndeparture = 200\n";

        Properties input = loadInput(data);

        Configuration props = new Configuration();
        try {
            props.load(input);
        } catch (ConfigurationException e) {
            fail("Unexpected exception: " + e.getMessage());
            return;
        }

        assertEquals(10, props.getInterval());
        assertEquals(100, props.getDuration());
        assertEquals(200, props.getDeparture());
    }

    @Test
    public void testNegativeValues() throws IOException {
        processBadInput("interval = -10\nduration = 100\ndeparture = 200\n");
        processBadInput("interval = 10\nduration = -100\ndeparture = 200\n");
        processBadInput("interval = 10\nduration = 100\ndeparture = -200\n");
    }

    @Test
    public void testInvalidDuration() throws IOException {
        processBadInput("interval = 10\nduration = 99\ndeparture = 200\n");
    }

    @Test
    public void testInvalidDeparture() throws IOException {
        processBadInput("interval = 10\nduration = 100\ndeparture = 199\n");
    }

    @Test
    public void testMissingAndNonNumericValues() throws IOException {
        processBadInput("duration = 100\ndeparture = 200\n");
        processBadInput("interval = abc\nduration = 100\ndeparture = 200\n");
    }

    private void processBadInput(String data) throws IOException {
        Properties input = loadInput(data);

        boolean failed = false;
        Configuration props = new Configuration();
        try {
            props.load(input);
        } catch (ConfigurationException e) {
            failed = true;
        }

        assertTrue(failed);
    }

    private Properties loadInput(String data) throws IOException {
        Properties input = new Properties();
        try (StringReader reader = new StringReader(data)) {
            input.load(reader);
        }
        return input;
    }
}
