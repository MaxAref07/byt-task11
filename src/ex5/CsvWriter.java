package ex5;

import java.io.PrintWriter;
import java.io.Writer;

public class CsvWriter {
    private final PrintWriter out;
    private final CsvFormatter formatter;

    public CsvWriter() {
        this(new PrintWriter(System.out, true));
    }

    public CsvWriter(Writer out) {
        this(new PrintWriter(out));
    }

    public CsvWriter(PrintWriter out) {
        this.out = out;
        this.formatter = new CsvFormatter();
    }

    public void write(String[][] lines) {
        for (String[] line : lines) {
            out.println(formatter.formatLine(line));
        }
        out.flush();
    }
}
