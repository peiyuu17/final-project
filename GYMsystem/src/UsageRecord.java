import java.time.Duration;
import java.time.LocalDateTime;

public class UsageRecord {
    private final Facility facility;
    private final Duration duration;
    private final LocalDateTime timestamp;

    public UsageRecord(Facility facility, Duration duration) {
        this.facility = facility;
        this.duration = duration;
        this.timestamp = LocalDateTime.now();
    }

    public Facility getFacility() {
        return facility;
    }

    public Duration getDuration() {
        return duration;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
