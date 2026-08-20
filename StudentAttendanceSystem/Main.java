import java.util.Scanner;

public class Main {

    private static Scanner scanner =
            new Scanner(System.in);

    private static AttendanceService attendanceService =
            new AttendanceService();

    private static AttendanceReport attendanceReport;

    public static void main(String[] args) {

        attendanceReport =
                new AttendanceReport(
                        attendanceService.getPeople(),
                        attendanceService.getRecords()
                );

        while (true) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    addEmployee();
                    break;

                case 3:
                    markAttendance();
                    break;

                case 4:
                    viewAttendance();
                    break;

                case 5:
                    generateReport();
                    break;

                case 6:
                    attendanceReport.generateAllReports();
                    break;

                case 7:
                    viewAllPeople();
                    break;

                case 8:
                    searchPerson();
                    break;

                case 9:
                    System.out.println(
                            "Thank you for using Smart Attendance System."
                    );
                    scanner.close();
                    return;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }

    private static void displayMenu() {

        System.out.println("\n=================================");
        System.out.println("     SMART ATTENDANCE SYSTEM");
        System.out.println("=================================");
        System.out.println("1. Add Student");
        System.out.println("2. Add Employee");
        System.out.println("3. Mark Attendance");
        System.out.println("4. View Attendance");
        System.out.println("5. Generate Individual Report");
        System.out.println("6. Generate All Reports");
        System.out.println("7. View All People");
        System.out.println("8. Search Person");
        System.out.println("9. Exit");
        System.out.println("=================================");
    }

    private static void addStudent() {

        System.out.println("\n--- Add Student ---");

        String id = readString("Enter Student ID: ");

        if (attendanceService.findPerson(id) != null) {
            System.out.println("ID already exists.");
            return;
        }

        String name = readString("Enter Student Name: ");

        String department =
                readString("Enter Department: ");

        String course =
                readString("Enter Course: ");

        int year =
                readInt("Enter Year: ");

        Student student =
                new Student(
                        id,
                        name,
                        department,
                        course,
                        year
                );

        attendanceService.addPerson(student);

        System.out.println(
                "Student added successfully."
        );
    }

    private static void addEmployee() {

        System.out.println("\n--- Add Employee ---");

        String id =
                readString("Enter Employee ID: ");

        if (attendanceService.findPerson(id) != null) {
            System.out.println("ID already exists.");
            return;
        }

        String name =
                readString("Enter Employee Name: ");

        String department =
                readString("Enter Department: ");

        String designation =
                readString("Enter Designation: ");

        Employee employee =
                new Employee(
                        id,
                        name,
                        department,
                        designation
                );

        attendanceService.addPerson(employee);

        System.out.println(
                "Employee added successfully."
        );
    }

    private static void markAttendance() {

        System.out.println("\n--- Mark Attendance ---");

        String id =
                readString("Enter Person ID: ");

        Person person =
                attendanceService.findPerson(id);

        if (person == null) {
            System.out.println("Person not found.");
            return;
        }

        System.out.println(
                "Person: " + person.getName()
        );

        System.out.println("1. Present");
        System.out.println("2. Absent");
        System.out.println("3. Late");

        int choice =
                readInt("Select status: ");

        AttendanceStatus status;

        switch (choice) {

            case 1:
                status = AttendanceStatus.PRESENT;
                break;

            case 2:
                status = AttendanceStatus.ABSENT;
                break;

            case 3:
                status = AttendanceStatus.LATE;
                break;

            default:
                System.out.println(
                        "Invalid status."
                );
                return;
        }

        attendanceService.markAttendance(
                id,
                status
        );
    }

    private static void viewAttendance() {

        System.out.println("\n--- View Attendance ---");

        String id =
                readString("Enter Person ID: ");

        attendanceService.viewAttendance(id);
    }

    private static void generateReport() {

        System.out.println(
                "\n--- Generate Individual Report ---"
        );

        String id =
                readString("Enter Person ID: ");

        attendanceReport.generateReport(id);
    }

    private static void viewAllPeople() {

        System.out.println("\n--- All People ---");

        if (attendanceService.getPeople().isEmpty()) {
            System.out.println("No people registered.");
            return;
        }

        for (Person person :
                attendanceService.getPeople()) {

            System.out.println(person);
        }
    }

    private static void searchPerson() {

        System.out.println("\n--- Search Person ---");

        String id =
                readString("Enter Person ID: ");

        Person person =
                attendanceService.findPerson(id);

        if (person == null) {
            System.out.println("Person not found.");
        } else {
            System.out.println(person);
        }
    }

    private static String readString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

    private static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                        scanner.nextLine()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }
}