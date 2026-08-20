import java.time.LocalDate;
import java.time.LocalTime;

public class AttendanceRecord {

    private String personId;
    private LocalDate date;
    private LocalTime time;
    private AttendanceStatus status;

    public AttendanceRecord(String personId,
                            LocalDate date,
                            LocalTime time,
                            AttendanceStatus status) {

        this.personId = personId;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public String getPersonId() {
        return personId;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Person ID: " + personId +
                ", Date: " + date +
                ", Time: " + time +
                ", Status: " + status;
    }
}