import java.util.PriorityQueue;
import java.util.Comparator;

class EmergencyPatient implements Comparable<EmergencyPatient> {
    private String id;
    private String name;
    private int priority;

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public int getPriority() { return priority; }
    public String getName() { return name; }

    @Override
    public int compareTo(EmergencyPatient other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        String type = (priority == 1) ? "CẤP CỨU" : "Thường";
        return String.format("[%s] ID: %s | Tên: %s", type, id, name);
    }
}

class EmergencyQueue {
    private PriorityQueue<EmergencyPatient> pQueue = new PriorityQueue<>();

    public void addPatient(EmergencyPatient p) {
        pQueue.add(p);
        System.out.println("-> Đã tiếp nhận: " + p.getName() + " (Mức độ: " + p.getPriority() + ")");
    }

    public EmergencyPatient callNextPatient() {
        if (!pQueue.isEmpty()) {
            return pQueue.poll();
        }
        return null;
    }

    public void displayQueue() {
        if (pQueue.isEmpty()) {
            System.out.println("Hàng đợi trống.");
            return;
        }
        System.out.println("\n--- DANH SÁCH CHỜ (Thứ tự ưu tiên sẽ được thực thi) ---");
        Object[] array = pQueue.toArray();
        for (Object obj : array) {
            System.out.println(obj);
        }
        System.out.println("------------------------------------------------------\n");
    }
}

public class Bai4 {
    public static void main(String[] args) {
        EmergencyQueue emergencyRoom = new EmergencyQueue();

        // Giả lập tiếp nhận bệnh nhân
        emergencyRoom.addPatient(new EmergencyPatient("BN01", "Nguyễn Văn Thường", 2));
        emergencyRoom.addPatient(new EmergencyPatient("BN02", "Lê Cấp Cứu", 1)); // Đến sau nhưng ưu tiên cao
        emergencyRoom.addPatient(new EmergencyPatient("BN03", "Trần Bình Thường", 2));
        emergencyRoom.addPatient(new EmergencyPatient("BN04", "Phạm Nguy Kịch", 1)); // Đến sau cùng nhưng ưu tiên cao

        emergencyRoom.displayQueue();

        // Bác sĩ gọi khám
        System.out.println("*** Bác sĩ gọi bệnh nhân tiếp theo ***");

        // Lần 1: Sẽ gọi Lê Cấp Cứu (Mức 1)
        System.out.println("Lần gọi 1: " + emergencyRoom.callNextPatient());

        // Lần 2: Sẽ gọi Phạm Nguy Kịch (Mức 1) - Vì cùng mức 1 và đến trước trong nhóm mức 1
        System.out.println("Lần gọi 2: " + emergencyRoom.callNextPatient());

        // Lần 3: Hết mức 1 mới đến mức 2
        System.out.println("Lần gọi 3: " + emergencyRoom.callNextPatient());

        System.out.println("\nSau khi đã gọi 3 người:");
        emergencyRoom.displayQueue();
    }
}