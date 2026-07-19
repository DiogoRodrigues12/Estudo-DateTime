import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Consultation {
    private String name;
    private LocalDate date;
    private LocalTime time;
    private LocalDateTime dateTime;

    Consultation (String name, LocalDate date, LocalTime time) {
        this.name = name;
        this.date = date;
        this.time = time;
        dateTime = LocalDateTime.of(date, time);

    }

    public String getName() {
        return name;
    }

    public LocalTime getTime() {
        return time;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void changeTime(LocalTime time) {
        this.time = time;
        dateTime = LocalDateTime.of(date, time);
    }
}
