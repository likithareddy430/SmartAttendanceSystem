public interface AttendanceTracker {

    void markAttendance(String personId, AttendanceStatus status);

    void viewAttendance(String personId);

    boolean hasAttendanceToday(String personId);
}