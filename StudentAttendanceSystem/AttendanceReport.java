import java.util.List;

public class AttendanceReport implements ReportGenerator {

    private List<Person> people;
    private List<AttendanceRecord> records;

    public AttendanceReport(List<Person> people,
                            List<AttendanceRecord> records) {

        this.people = people;
        this.records = records;
    }

    private Person findPerson(String id) {

        for (Person person : people) {

            if (person.getId().equalsIgnoreCase(id)) {
                return person;
            }
        }

        return null;
    }

    @Override
    public void generateReport(String personId) {

        Person person = findPerson(personId);

        if (person == null) {
            System.out.println("Person not found.");
            return;
        }

        int present = 0;
        int absent = 0;
        int late = 0;

        System.out.println("\n=================================");
        System.out.println("        ATTENDANCE REPORT");
        System.out.println("=================================");

        System.out.println("ID: " + person.getId());
        System.out.println("Name: " + person.getName());
        System.out.println("Type: " + person.getPersonType());
        System.out.println("Department: " + person.getDepartment());

        System.out.println("---------------------------------");

        for (AttendanceRecord record : records) {

            if (record.getPersonId()
                    .equalsIgnoreCase(personId)) {

                System.out.println(record);

                switch (record.getStatus()) {

                    case PRESENT:
                        present++;
                        break;

                    case ABSENT:
                        absent++;
                        break;

                    case LATE:
                        late++;
                        break;
                }
            }
        }

        int total = present + absent + late;

        double percentage = 0;

        if (total > 0) {
            percentage =
                    ((double) present / total) * 100;
        }

        System.out.println("---------------------------------");
        System.out.println("Present : " + present);
        System.out.println("Absent  : " + absent);
        System.out.println("Late    : " + late);
        System.out.println("Total   : " + total);

        System.out.printf(
                "Attendance Percentage: %.2f%%\n",
                percentage
        );

        System.out.println("=================================");
    }

    @Override
    public void generateAllReports() {

        if (people.isEmpty()) {
            System.out.println("No people registered.");
            return;
        }

        for (Person person : people) {
            generateReport(person.getId());
        }
    }
}