import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class TreatmentStep {
    private String description;
    private String time;

    public TreatmentStep(String description, String time) {
        this.description = description;
        this.time = time;
    }

    @Override
    public String toString() {
        return "[" + time + "] " + description;
    }
}

class EmergencyCase {
    private String patientName;
    private Stack<TreatmentStep> steps = new Stack<>();

    public EmergencyCase(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientName() { return patientName; }

    public void addStep(TreatmentStep step) {
        steps.push(step);
        System.out.println("   -> Thêm bước: " + step);
    }

    public TreatmentStep undoStep() {
        if (!steps.isEmpty()) {
            TreatmentStep undone = steps.pop();
            System.out.println("   <- Đã Undo bước: " + undone);
            return undone;
        }
        System.out.println("   (!) Không có bước nào để Undo.");
        return null;
    }

    public void displaySteps() {
        System.out.println("Lịch sử điều trị của " + patientName + ":");
        if (steps.isEmpty()) {
            System.out.println("   (Trống)");
        } else {
            for (TreatmentStep s : steps) {
                System.out.println("   " + s);
            }
        }
    }
}

class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases = new LinkedList<>();

    // Bệnh nhân mới vào viện (Enqueue)
    public void addCase(EmergencyCase c) {
        cases.add(c);
        System.out.println("== Đã tiếp nhận ca cấp cứu: " + c.getPatientName() + " ==");
    }

    public EmergencyCase getNextCase() {
        return cases.poll();
    }

    public boolean isEmpty() {
        return cases.isEmpty();
    }
}

public class Bai5 {
    public static void main(String[] args) {
        EmergencyCaseQueue hospitalQueue = new EmergencyCaseQueue();
        hospitalQueue.addCase(new EmergencyCase("Bệnh nhân A"));
        hospitalQueue.addCase(new EmergencyCase("Bệnh nhân B"));

        System.out.println("\n--- BẮT ĐẦU XỬ LÝ CA 1 ---");
        EmergencyCase currentCase = hospitalQueue.getNextCase();
        if (currentCase != null) {
            currentCase.addStep(new TreatmentStep("Tiếp nhận tại sảnh", "08:00"));
            currentCase.addStep(new TreatmentStep("Đo huyết áp và nhịp tim", "08:05"));
            currentCase.addStep(new TreatmentStep("Tiêm thuốc giảm đau (Nhầm liều)", "08:10"));
            currentCase.undoStep();

            currentCase.addStep(new TreatmentStep("Tiêm thuốc giảm đau (Đúng liều)", "08:12"));
            currentCase.displaySteps();
        }

        System.out.println("\n--- BẮT ĐẦU XỬ LÝ CA 2 ---");
        EmergencyCase nextCase = hospitalQueue.getNextCase();
        if (nextCase != null) {
            nextCase.addStep(new TreatmentStep("Sơ cứu vết thương", "08:20"));
            nextCase.displaySteps();
        }
    }
}