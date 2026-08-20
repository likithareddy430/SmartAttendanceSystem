import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AttendanceService implements AttendanceTracker {

    private List<Person> people;
    private List<AttendanceRecord> records;

    public AttendanceService() {
        people = new ArrayList<>();
        records = new ArrayList<>();
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public Person findPerson(String id) {

        for (Person person : people) {

            if (person.getId().equalsIgnoreCase(id)) {
                return person;
            }
        }

        return null;
    }

    @Override
    public void markAttendance(String personId,
                                AttendanceStatus status) {

        Person person = findPerson(personId);

        if (person == null) {
            System.out.println("Person not found.");
            return;
        }

        if (hasAttendanceToday(personId)) {
            System.out.println(
                    "Attendance already marked for today."
            );
            return;
        }

        AttendanceRecord record = new AttendanceRecord(
                personId,
                LocalDate.now(),
                LocalTime.now(),
                status
        );

        records.add(record);

        System.out.println(
                "Attendance marked successfully."
        );
    }

    @Override
    public void viewAttendance(String personId) {

        boolean found = false;

        for (AttendanceRecord record : records) {

            if (record.getPersonId()
                    .equalsIgnoreCase(personId)) {

                System.out.println(record);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No attendance records found."
            );
        }
    }

    @Override
    public boolean hasAttendanceToday(String personId) {

        LocalDate today = LocalDate.now();

        for (AttendanceRecord record : records) {

            if (record.getPersonId()
                    .equalsIgnoreCase(personId)
                    &&
                    record.getDate().equals(today)) {

                return true;
            }
        }

        return false;
    }

    public List<Person> getPeople() {
        return people;
    }

    public List<AttendanceRecord> getRecords() {
        return records;
    }
}