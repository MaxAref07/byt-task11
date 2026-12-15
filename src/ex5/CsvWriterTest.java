package ex5;

import org.junit.Test;

import java.io.StringWriter;

import static org.junit.Assert.assertEquals;

public class CsvWriterTest {

    @Test
    public void testWriter() {
        StringWriter output = new StringWriter();
        CsvWriter writer = new CsvWriter(output);
        String[][] lines = new String[][] {
                new String[] {},
                new String[] { "only one field" },
                new String[] { "two", "fields" },
                new String[] { "", "contents", "several words included" },
                new String[] { ",", "embedded , commas, included",
                        "trailing comma," },
                new String[] { "\"", "embedded \" quotes",
                        "multiple \"\"\" quotes\"\"" },
                new String[] { "mixed commas, and \"quotes\"", "simple field" } };

        String nl = System.lineSeparator();
        String expected = "" + nl
                + "only one field" + nl
                + "two,fields" + nl
                + ",contents,several words included" + nl
                + "\",\",\"embedded , commas, included\",\"trailing comma,\"" + nl
                + "\"\"\"\",\"embedded \"\" quotes\",\"multiple \"\"\"\"\"\" quotes\"\"\"\"\"" + nl
                + "\"mixed commas, and \"\"quotes\"\"\",simple field" + nl;

        writer.write(lines);
        assertEquals(expected, output.toString());
    }
}
