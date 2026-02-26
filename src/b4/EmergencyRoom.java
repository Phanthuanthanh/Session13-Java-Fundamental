package b4;
import java.util.LinkedList;

public class EmergencyRoom {

    private LinkedList<String> queue;

    public EmergencyRoom() {
        queue = new LinkedList<>();
    }

    public void patientCheckIn(String name) {
        queue.addLast(name);
    }

    public void emergencyCheckIn(String name) {
        queue.addFirst(name);
    }

    public void treatPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không còn bệnh nhân.");
            return;
        }

        String patient = queue.removeFirst();

        if (patient.equals("C")) {
            System.out.println("Đang cấp cứu: " + patient);
        } else {
            System.out.println("Đang khám: " + patient);
        }
    }
}

