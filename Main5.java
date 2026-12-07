
abstract class Attendance {

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Working Hours: " +
                           calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {
    double loginTime;
    double logoutTime;

    OfficeAttendance(double loginTime, double logoutTime) {
        this.loginTime = loginTime;
        this.logoutTime = logoutTime;
    }

    double calculateWorkingHours() {
        return logoutTime - loginTime;
    }
}

class RemoteAttendance extends Attendance {
    double morningHours;
    double eveningHours;

    RemoteAttendance(double morningHours, double eveningHours) {
        this.morningHours = morningHours;
        this.eveningHours = eveningHours;
    }

    double calculateWorkingHours() {
        return morningHours + eveningHours;
    }
}

public class Main5 {
    public static void main(String[] args) {

        Attendance office = new OfficeAttendance(9, 17);
        Attendance remote = new RemoteAttendance(4, 3.5);

        System.out.println("Office Attendance Report");
        office.displayAttendance();

        System.out.println("\nRemote Attendance Report");
        remote.displayAttendance();
    }
}
