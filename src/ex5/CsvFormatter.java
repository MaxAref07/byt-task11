package ex5;

public class CsvFormatter {

    public String formatLine(String[] fields) {
        if (fields.length == 0) {
            return "";
        }

        StringBuilder line = new StringBuilder();
        line.append(formatField(fields[0]));
        for (int i = 1; i < fields.length; i++) {
            line.append(',');
            line.append(formatField(fields[i]));
        }
        return line.toString();
    }

    public String formatField(String field) {
        if (needsQuoting(field)) {
            return formatQuoted(field);
        }
        return field;
    }

    private boolean needsQuoting(String field) {
        return field.indexOf(',') != -1 || field.indexOf('"') != -1;
    }

    private String formatQuoted(String field) {
        return "\"" + field.replace("\"", "\"\"") + "\"";
    }
}
