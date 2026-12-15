package ex2;

import java.util.Properties;

public class Configuration {
    private int interval;
    private int duration;
    private int departure;

    public int getInterval() {
        return interval;
    }

    public int getDuration() {
        return duration;
    }

    public int getDeparture() {
        return departure;
    }

    public void load(Properties props) throws ConfigurationException {
        int newInterval = readPositiveInt(props, "interval", "monitor interval");
        int newDuration = readMultipleOfInterval(props, "duration", "duration", newInterval);
        int newDeparture = readMultipleOfInterval(props, "departure", "departure offset", newInterval);

        this.interval = newInterval;
        this.duration = newDuration;
        this.departure = newDeparture;
    }

    private int readPositiveInt(Properties props, String key, String label) throws ConfigurationException {
        String valueString = props.getProperty(key);
        if (valueString == null) {
            throw new ConfigurationException(label);
        }

        int value;
        try {
            value = Integer.parseInt(valueString);
        } catch (NumberFormatException e) {
            throw new ConfigurationException(label + " must be an integer", e);
        }

        if (value <= 0) {
            throw new ConfigurationException(label + " > 0");
        }

        return value;
    }

    private int readMultipleOfInterval(Properties props, String key, String label, int interval)
            throws ConfigurationException {
        int value = readPositiveInt(props, key, label);
        if (value % interval != 0) {
            throw new ConfigurationException(key + " % interval");
        }
        return value;
    }
}
