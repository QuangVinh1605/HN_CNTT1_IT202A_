import java.util.Stack;

class MedicationProcessChecker {
    private Stack<String> stack = new Stack<>();

    public boolean checkProcess(String[] actions) {
        reset();

        for (String action : actions) {
            if (action.equalsIgnoreCase("PUSH")) {
                stack.push("Thuốc");
                System.out.println("-> Đang phát thuốc (PUSH)");
            }
            else if (action.equalsIgnoreCase("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("(!) SAI LẦM: Cố tình hoàn tất (POP) khi chưa có thuốc được phát!");
                    return false;
                }
                stack.pop();
                System.out.println("<- Đã hoàn tất phát thuốc (POP)");
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("(!) SAI LẦM: Kết thúc ca trực nhưng vẫn còn " + stack.size() + " thao tác chưa hoàn tất!");
            return false;
        }

        return true;
    }

    public void reset() {
        stack.clear();
    }
}

public class Bai3 {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();

        // Trường hợp 1: Hợp lệ
        System.out.println("--- KIỂM TRA QUY TRÌNH 1 ---");
        String[] process1 = {"PUSH", "PUSH", "POP", "POP"};
        if (checker.checkProcess(process1)) {
            System.out.println("=> KẾT LUẬN: Quy trình HỢP LỆ.");
        } else {
            System.out.println("=> KẾT LUẬN: Quy trình KHÔNG HỢP LỆ.");
        }

        // Trường hợp 2: Sai do POP khi rỗng
        System.out.println("\n--- KIỂM TRA QUY TRÌNH 2 ---");
        String[] process2 = {"PUSH", "POP", "POP"};
        if (checker.checkProcess(process2)) {
            System.out.println("=> KẾT LUẬN: Quy trình HỢP LỆ.");
        } else {
            System.out.println("=> KẾT LUẬN: Quy trình KHÔNG HỢP LỆ.");
        }

        // Trường hợp 3: Sai do kết thúc vẫn còn thuốc (Stack không rỗng)
        System.out.println("\n--- KIỂM TRA QUY TRÌNH 3 ---");
        String[] process3 = {"PUSH", "PUSH", "POP"};
        if (checker.checkProcess(process3)) {
            System.out.println("=> KẾT LUẬN: Quy trình HỢP LỆ.");
        } else {
            System.out.println("=> KẾT LUẬN: Quy trình KHÔNG HỢP LỆ.");
        }
    }
}