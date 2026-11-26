package software.creational.singleton;

public class task1main {

    public static void main(String[] args) {
        // three modules ask for the connection
        DatabaseConnectionManager studentPortal = DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager feeBillingService = DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager attendanceTracker = DatabaseConnectionManager.getInstance();

        // identity hash codes
        System.out.println("StudentPortal HashCode:     " + System.identityHashCode(studentPortal));
        System.out.println("FeeBillingService HashCode: " + System.identityHashCode(feeBillingService));
        System.out.println("AttendanceTracker HashCode: " + System.identityHashCode(attendanceTracker));

        // one query from each module
        studentPortal.executeQuery("StudentPortal", "SELECT * FROM students");
        feeBillingService.executeQuery("FeeBillingService", "SELECT * FROM fee_vouchers");
        attendanceTracker.executeQuery("AttendanceTracker", "SELECT * FROM attendance");

        // prove single instance with ==
        System.out.println("studentPortal == feeBillingService: " + (studentPortal == feeBillingService));
        System.out.println("feeBillingService == attendanceTracker: " + (feeBillingService == attendanceTracker));
        System.out.println("Constructor executed " + DatabaseConnectionManager.getConstructorCount() + " time(s)");
    }
}