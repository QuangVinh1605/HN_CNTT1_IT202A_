import java.util.LinkedList;
import java.util.Queue;

class Patient1 {
    private String id;
    private String name;
    private int age;

    public Patient1(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }

    @Override
    public String toString() {
        return "Mã BN: " + id + " | Tên: " + name + " | Tuổi: " + age;
    }
}

class PatientQueue {
    private Queue<Patient1> queue = new LinkedList<>();

    public void addPatient(Patient1 p) {
        queue.add(p);
        System.out.println("-> Bệnh nhân " + p.getName() + " đã vào hàng đợi.");
    }

    public Patient1 callNextPatient() {
        if (!queue.isEmpty()) {
            return queue.poll(); // Lấy và xóa khỏi Queue
        }
        return null;
    }

    public Patient1 peekNextPatient() {
        if (!queue.isEmpty()) {
            return queue.peek(); // Chỉ xem, không xóa
        }
        return null;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // Hiển thị danh sách người đang chờ
    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi hiện tại đang trống.");
        } else {
            System.out.println("\n--- DANH SÁCH BỆNH NHÂN ĐANG CHỜ KHÁM ---");
            for (Patient1 p : queue) {
                System.out.println(p);
            }
            System.out.println("-----------------------------------------\n");
        }
    }
}

public class Bai2 {
    public static void main(String[] args) {
        PatientQueue clinic = new PatientQueue();

        // Thêm các đối tượng Patient1 vào hàng đợi
        clinic.addPatient(new Patient1("BN01", "Nguyễn Văn A", 20));
        clinic.addPatient(new Patient1("BN02", "Trần Thị B", 45));
        clinic.addPatient(new Patient1("BN03", "Lê Văn C", 10));

        // Hiển thị danh sách đang chờ
        clinic.displayQueue();

        // Xem ai là người tiếp theo (Peek)
        System.out.println("Bệnh nhân tiếp theo dự kiến: " + clinic.peekNextPatient());

        // Bác sĩ gọi khám (Poll)
        System.out.println("\n*** Bác sĩ gọi khám... ***");
        Patient1 p = clinic.callNextPatient();
        if (p != null) {
            System.out.println("Đang khám cho bệnh nhân: " + p);
        }

        // Kiểm tra lại danh sách sau khi đã gọi 1 người
        clinic.displayQueue();
    }
}