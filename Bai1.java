import java.util.Stack;

// 1. Lớp lưu trữ hành động chỉnh sửa
class EditAction {
    private String description;
    private String time;

    public EditAction(String description, String time) {
        this.description = description;
        this.time = time;
    }

    @Override
    public String toString() {
        return "Thời gian: " + time + " | Mô tả: " + description;
    }
}

// 2. Lớp quản lý lịch sử sử dụng Stack
class MedicalRecordHistory {
    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("-> Đã thêm: " + action);
    }

    public EditAction undoEdit() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }

    public EditAction getLatestEdit() {
        if (!history.isEmpty()) {
            return history.peek();
        }
        return null;
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("Lịch sử đang trống.");
        } else {
            System.out.println("\n--- DANH SÁCH LỊCH SỬ CHỈNH SỬA ---");
            for (EditAction action : history) {
                System.out.println(action);
            }
            System.out.println("----------------------------------\n");
        }
    }
}

public class Bai1 {
    public static void main(String[] args) {
        MedicalRecordHistory manager = new MedicalRecordHistory();

        // Giả lập bác sĩ chỉnh sửa hồ sơ
        manager.addEdit(new EditAction("Sửa nhóm máu từ A sang O", "09:00"));
        manager.addEdit(new EditAction("Cập nhật chiều cao: 175cm", "09:15"));
        manager.addEdit(new EditAction("Thêm chẩn đoán: Sốt xuất huyết", "09:30"));

        // Hiển thị danh sách ban đầu
        manager.displayHistory();

        // Xem cái gần nhất (Peek)
        System.out.println("Hành động gần nhất: " + manager.getLatestEdit());

        // Thực hiện Hoàn tác (Undo - Pop)
        System.out.println("\n*** Thực hiện lệnh Hoàn tác (Undo) ***");
        EditAction undone = manager.undoEdit();
        if (undone != null) {
            System.out.println("Đã hủy bỏ: " + undone);
        }

        // Hiển thị lại sau khi đã xóa cái mới nhất
        manager.displayHistory();
    }
}