import java.util.*;
import java.util.regex.Pattern;

public class StudentManager {
    private List<Student> studentList;
    private Scanner scanner;
    private int nextId = 1;

    public StudentManager() {
        this.studentList = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        // Khởi tạo dữ liệu mẫu với mã sinh viên BH format
        studentList.add(new Student(nextId++, "BH0001", "Nguyen Van A", 20, "CNTT"));
        studentList.add(new Student(nextId++, "BH0002", "Tran Thi B", 22, "Kinh Doanh"));
        studentList.add(new Student(nextId++, "BH0003", "Le Van C", 19, "Marketing"));
    }

    // Kiểm tra mã sinh viên đã tồn tại chưa
    private boolean isStudentCodeExists(String studentCode) {
        for (Student student : studentList) {
            if (student.getStudentCode().equalsIgnoreCase(studentCode)) {
                return true;
            }
        }
        return false;
    }



    // Tự động tạo mã sinh viên mới theo định dạng BH
    private String generateNewStudentCode() {
        int maxCode = 0;

        // Tìm mã lớn nhất hiện có
        for (Student student : studentList) {
            String code = student.getStudentCode().toUpperCase();
            if (code.startsWith("BH")) {
                try {
                    int num = Integer.parseInt(code.substring(2));
                    if (num > maxCode) {
                        maxCode = num;
                    }
                } catch (NumberFormatException e) {
                    // Bỏ qua nếu không phải số
                }
            }
        }

        // Tạo mã mới
        return String.format("BH%04d", maxCode + 1);
    }

    // 1. Thêm sinh viên (có mã sinh viên)
    public void addStudent() {
        System.out.println("════════════════════════════════════════");
        System.out.println("          THÊM SINH VIÊN MỚI");
        System.out.println("════════════════════════════════════════");

        try {
            // Nhập mã sinh viên
            String studentCode;
            while (true) {
                System.out.print("Nhập Mã sinh viên (VD: BH0001) hoặc Enter để tự động tạo: ");
                studentCode = scanner.nextLine().trim();

                if (studentCode.isEmpty()) {
                    // Tự động tạo mã mới
                    studentCode = generateNewStudentCode();
                    System.out.println("📝 Mã sinh viên tự động: " + studentCode);
                    break;
                }


                if (isStudentCodeExists(studentCode)) {
                    System.out.println("❌ Mã sinh viên đã tồn tại! Vui lòng nhập mã khác.");
                    continue;
                }

                break;
            }

            System.out.print("Nhập Họ và tên: ");
            String name = scanner.nextLine();

            System.out.print("Nhập Tuổi: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Nhập Ngành học: ");
            String major = scanner.nextLine();

            // Tạo đối tượng Student mới
            Student newStudent = new Student(nextId++, studentCode.toUpperCase(), name, age, major);
            studentList.add(newStudent);

            System.out.println("\n✅ THÊM THÀNH CÔNG!");
            System.out.println(newStudent.getDetailInfo());

        } catch (NumberFormatException e) {
            System.out.println("\n❌ Lỗi: Tuổi phải là số nguyên!");
        } catch (Exception e) {
            System.out.println("\n❌ Đã xảy ra lỗi: " + e.getMessage());
        }
    }

    // 2. Xem danh sách sinh viên
    public void viewStudentList() {
        System.out.println("════════════════════════════════════════");
        System.out.println("        DANH SÁCH SINH VIÊN");
        System.out.println("════════════════════════════════════════");

        if (studentList.isEmpty()) {
            System.out.println("📭 Danh sách sinh viên trống.");
            return;
        }

        System.out.println("┌─────┬────────────┬──────────────────────┬──────┬─────────────────┐");
        System.out.printf("│ %-3s │ %-10s │ %-20s │ %-4s │ %-15s │\n",
                "ID", "Mã SV", "Họ và tên", "Tuổi", "Ngành học");
        System.out.println("├─────┼────────────┼──────────────────────┼──────┼─────────────────┤");

        for (Student student : studentList) {
            System.out.printf("│ %-3d │ %-10s │ %-20s │ %-4d │ %-15s │\n",
                    student.getStudentId(),
                    student.getStudentCode(),
                    student.getName(),
                    student.getAge(),
                    student.getMajor());
        }
        System.out.println("└─────┴────────────┴──────────────────────┴──────┴─────────────────┘");
        System.out.println("Tổng số: " + studentList.size() + " sinh viên");
    }

    // 3. Tìm kiếm sinh viên
    public void searchStudent() {
        System.out.println("════════════════════════════════════════");
        System.out.println("           TÌM KIẾM SINH VIÊN");
        System.out.println("════════════════════════════════════════");
        System.out.println("1. Tìm theo ID");
        System.out.println("2. Tìm theo mã sinh viên");
        System.out.println("3. Tìm theo tên");
        System.out.print("Chọn phương thức tìm kiếm: ");

        String choice = scanner.nextLine();
        long startTime = System.nanoTime();

        switch(choice) {
            case "1":
                searchById();
                break;
            case "2":
                searchByCode();
                break;
            case "3":
                searchByName();
                break;
            default:
                System.out.println("⚠️ Lựa chọn không hợp lệ!");
                return;
        }

        long endTime = System.nanoTime();
        System.out.printf("⏱️  Thời gian tìm kiếm: %.3f ms\n", (endTime - startTime) / 1000000.0);
    }

    private void searchById() {
        System.out.print("Nhập ID cần tìm: ");
        try {
            int searchId = Integer.parseInt(scanner.nextLine());

            for (Student student : studentList) {
                if (student.getStudentId() == searchId) {
                    System.out.println("\n✅ ĐÃ TÌM THẤY:");
                    System.out.println(student.getDetailInfo());
                    return;
                }
            }
            System.out.println("\n❌ Không tìm thấy sinh viên với ID: " + searchId);

        } catch (NumberFormatException e) {
            System.out.println("\n❌ ID phải là số nguyên!");
        }
    }

    private void searchByCode() {
        System.out.print("Nhập mã sinh viên cần tìm (VD: BH0001): ");
        String searchCode = scanner.nextLine().toUpperCase();

        for (Student student : studentList) {
            if (student.getStudentCode().equalsIgnoreCase(searchCode)) {
                System.out.println("\n✅ ĐÃ TÌM THẤY:");
                System.out.println(student.getDetailInfo());
                return;
            }
        }
        System.out.println("\n❌ Không tìm thấy sinh viên với mã: " + searchCode);
    }

    private void searchByName() {
        System.out.print("Nhập tên (hoặc một phần tên) cần tìm: ");
        String searchName = scanner.nextLine().toLowerCase();

        List<Student> foundStudents = new ArrayList<>();
        for (Student student : studentList) {
            if (student.getName().toLowerCase().contains(searchName)) {
                foundStudents.add(student);
            }
        }

        if (!foundStudents.isEmpty()) {
            System.out.println("\n✅ Tìm thấy " + foundStudents.size() + " sinh viên:");
            for (Student student : foundStudents) {
                System.out.println(student);
            }
        } else {
            System.out.println("\n❌ Không tìm thấy sinh viên nào với tên: " + searchName);
        }
    }

    // 4. Chỉnh sửa sinh viên
    public void editStudent() {
        System.out.println("════════════════════════════════════════");
        System.out.println("         CHỈNH SỬA SINH VIÊN");
        System.out.println("════════════════════════════════════════");
        System.out.print("Nhập mã sinh viên cần chỉnh sửa (VD: BH0001): ");

        String editCode = scanner.nextLine().toUpperCase();
        Student studentToEdit = null;

        for (Student student : studentList) {
            if (student.getStudentCode().equals(editCode)) {
                studentToEdit = student;
                break;
            }
        }

        if (studentToEdit == null) {
            System.out.println("\n❌ Không tìm thấy sinh viên với mã: " + editCode);
            return;
        }

        System.out.println("\n📝 Đang chỉnh sửa thông tin:");
        System.out.println(studentToEdit.getDetailInfo());
        System.out.println("\nNhập thông tin mới (Enter để giữ nguyên):");

        // Cập nhật mã sinh viên mới (kiểm tra trùng lặp)
        while (true) {
            System.out.print("Mã sinh viên mới [" + studentToEdit.getStudentCode() + "]: ");
            String newCode = scanner.nextLine().trim();

            if (newCode.isEmpty()) {
                break; // Giữ nguyên
            }


            if (!newCode.equalsIgnoreCase(studentToEdit.getStudentCode()) &&
                    isStudentCodeExists(newCode)) {
                System.out.println("❌ Mã sinh viên đã tồn tại!");
                continue;
            }

            studentToEdit.setStudentCode(newCode.toUpperCase());
            break;
        }

        System.out.print("Tên mới [" + studentToEdit.getName() + "]: ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            studentToEdit.setName(newName);
        }

        System.out.print("Tuổi mới [" + studentToEdit.getAge() + "]: ");
        String newAgeStr = scanner.nextLine();
        if (!newAgeStr.trim().isEmpty()) {
            try {
                studentToEdit.setAge(Integer.parseInt(newAgeStr));
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Tuổi không hợp lệ, giữ nguyên giá trị cũ.");
            }
        }

        System.out.print("Ngành học mới [" + studentToEdit.getMajor() + "]: ");
        String newMajor = scanner.nextLine();
        if (!newMajor.trim().isEmpty()) {
            studentToEdit.setMajor(newMajor);
        }

        System.out.println("\n✅ CẬP NHẬT THÀNH CÔNG!");
        System.out.println("Thông tin sau khi cập nhật:");
        System.out.println(studentToEdit.getDetailInfo());
    }

    // 5. Xóa sinh viên
    public void removeStudent() {
        System.out.println("════════════════════════════════════════");
        System.out.println("            XÓA SINH VIÊN");
        System.out.println("════════════════════════════════════════");
        System.out.print("Nhập mã sinh viên cần xóa (VD: BH0001): ");

        String removeCode = scanner.nextLine().toUpperCase();

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getStudentCode().equals(removeCode)) {
                Student removedStudent = studentList.get(i);
                studentList.remove(i);

                System.out.println("\n✅ ĐÃ XÓA THÀNH CÔNG!");
                System.out.println("Thông tin sinh viên đã xóa:");
                System.out.println(removedStudent.getDetailInfo());
                System.out.println("\n📌 Tổng số sinh viên còn lại: " + studentList.size());
                return;
            }
        }

        System.out.println("\n❌ Không tìm thấy sinh viên với mã: " + removeCode);
    }

    // 6. Sắp xếp sinh viên
    public void sortStudent() {
        System.out.println("════════════════════════════════════════");
        System.out.println("           SẮP XẾP SINH VIÊN");
        System.out.println("════════════════════════════════════════");
        System.out.println("1. Theo ID (tăng dần)");
        System.out.println("2. Theo mã sinh viên (A-Z)");
        System.out.println("3. Theo tên (A-Z)");
        System.out.println("4. Theo tuổi (tăng dần)");
        System.out.println("5. Theo tuổi (giảm dần)");
        System.out.print("Chọn tiêu chí sắp xếp: ");

        String choice = scanner.nextLine();
        long startTime = System.nanoTime();

        switch (choice) {
            case "1":
                Collections.sort(studentList);
                System.out.println("\n✅ Đã sắp xếp theo ID (tăng dần).");
                break;
            case "2":
                Collections.sort(studentList, Comparator.comparing(Student::getStudentCode));
                System.out.println("\n✅ Đã sắp xếp theo mã sinh viên (A-Z).");
                break;
            case "3":
                Collections.sort(studentList, Comparator.comparing(Student::getName));
                System.out.println("\n✅ Đã sắp xếp theo tên (A-Z).");
                break;
            case "4":
                Collections.sort(studentList, Comparator.comparingInt(Student::getAge));
                System.out.println("\n✅ Đã sắp xếp theo tuổi (tăng dần).");
                break;
            case "5":
                Collections.sort(studentList, Comparator.comparingInt(Student::getAge).reversed());
                System.out.println("\n✅ Đã sắp xếp theo tuổi (giảm dần).");
                break;
            default:
                System.out.println("⚠️ Lựa chọn không hợp lệ!");
                return;
        }

        long endTime = System.nanoTime();
        System.out.printf("⏱️  Thời gian sắp xếp: %.3f ms\n", (endTime - startTime) / 1000000.0);
        viewStudentList();
    }

    // 7. Thống kê
    public void showStatistics() {
        System.out.println("════════════════════════════════════════");
        System.out.println("           THỐNG KÊ DỮ LIỆU");
        System.out.println("════════════════════════════════════════");

        if (studentList.isEmpty()) {
            System.out.println("📭 Không có dữ liệu để thống kê.");
            return;
        }

        int total = studentList.size();
        int sumAge = 0;
        int minAge = Integer.MAX_VALUE;
        int maxAge = Integer.MIN_VALUE;
        Set<String> majors = new HashSet<>();
        Set<String> studentCodes = new HashSet<>();

        for (Student student : studentList) {
            int age = student.getAge();
            sumAge += age;
            minAge = Math.min(minAge, age);
            maxAge = Math.max(maxAge, age);
            majors.add(student.getMajor());
            studentCodes.add(student.getStudentCode());
        }

        double avgAge = (double) sumAge / total;

        System.out.println("📊 TỔNG QUAN:");
        System.out.println("├─ Tổng số sinh viên: " + total);
        System.out.println("├─ Số mã sinh viên duy nhất: " + studentCodes.size());
        System.out.printf("├─ Tuổi trung bình: %.2f\n", avgAge);
        System.out.println("├─ Tuổi nhỏ nhất: " + minAge);
        System.out.println("├─ Tuổi lớn nhất: " + maxAge);
        System.out.println("└─ Số ngành học: " + majors.size());

        // Thống kê theo ngành
        if (!majors.isEmpty()) {
            System.out.println("\n📈 THỐNG KÊ THEO NGÀNH:");
            for (String major : majors) {
                long count = studentList.stream()
                        .filter(s -> s.getMajor().equals(major))
                        .count();
                System.out.printf("   • %-15s: %d sinh viên (%.1f%%)\n",
                        major, count, (count * 100.0 / total));
            }
        }

        // Thống kê theo độ tuổi
        System.out.println("\n👥 PHÂN BỐ ĐỘ TUỔI:");
        System.out.println("   • Dưới 20 tuổi: " +
                studentList.stream().filter(s -> s.getAge() < 20).count());
        System.out.println("   • Từ 20-25 tuổi: " +
                studentList.stream().filter(s -> s.getAge() >= 20 && s.getAge() <= 25).count());
        System.out.println("   • Trên 25 tuổi: " +
                studentList.stream().filter(s -> s.getAge() > 25).count());
    }

    // 8. Xuất tất cả mã sinh viên
    public void showAllStudentCodes() {
        System.out.println("════════════════════════════════════════");
        System.out.println("      DANH SÁCH MÃ SINH VIÊN (BH FORMAT)");
        System.out.println("════════════════════════════════════════");

        if (studentList.isEmpty()) {
            System.out.println("📭 Không có mã sinh viên nào.");
            return;
        }

        // Sắp xếp theo mã sinh viên
        List<Student> sortedByCode = new ArrayList<>(studentList);
        sortedByCode.sort(Comparator.comparing(Student::getStudentCode));

        System.out.println("┌────────────┬──────────────────────┬──────────────┐");
        System.out.printf("│ %-10s │ %-20s │ %-12s │\n", "Mã SV", "Họ và tên", "Ngành học");
        System.out.println("├────────────┼──────────────────────┼──────────────┤");

        for (Student student : sortedByCode) {
            System.out.printf("│ %-10s │ %-20s │ %-12s │\n",
                    student.getStudentCode(),
                    student.getName(),
                    student.getMajor());
        }

        System.out.println("└────────────┴──────────────────────┴──────────────┘");
        System.out.println("Tổng số: " + studentList.size() + " mã sinh viên");

        // Hiển thị mã tiếp theo có thể sử dụng
        System.out.println("📝 Mã tiếp theo có thể sử dụng: " + generateNewStudentCode());
    }

    // Hiển thị menu chính
    private void displayMenu() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("     HỆ THỐNG QUẢN LÝ SINH VIÊN (BH FORMAT)");
        System.out.println("═".repeat(50));
        System.out.println("1. 📝 Thêm sinh viên mới");
        System.out.println("2. 📋 Xem danh sách sinh viên");
        System.out.println("3. 🔍 Tìm kiếm sinh viên");
        System.out.println("4. ✏️  Chỉnh sửa thông tin");
        System.out.println("5. 🗑️  Xóa sinh viên");
        System.out.println("6. 🔄 Sắp xếp sinh viên");
        System.out.println("7. 📊 Thống kê dữ liệu");
        System.out.println("8. 📋 Xem danh sách mã sinh viên");
        System.out.println("9. 🚪 Thoát chương trình");
        System.out.println("═".repeat(50));
    }

    // Chạy chương trình
    public void run() {
        int choice = -1;
        while (choice != 9) {
            displayMenu();
            System.out.print("👉 Lựa chọn của bạn (1-9): ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Xóa bộ đệm

                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: viewStudentList(); break;
                    case 3: searchStudent(); break;
                    case 4: editStudent(); break;
                    case 5: removeStudent(); break;
                    case 6: sortStudent(); break;
                    case 7: showStatistics(); break;
                    case 8: showAllStudentCodes(); break;
                    case 9:
                        System.out.println("\n" + "═".repeat(50));
                        System.out.println("        CẢM ƠN ĐÃ SỬ DỤNG CHƯƠNG TRÌNH!");
                        System.out.println("               HẸN GẶP LẠI!");
                        System.out.println("═".repeat(50));
                        break;
                    default:
                        System.out.println("\n⚠️ Vui lòng chọn số từ 1 đến 9!");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n❌ Lỗi: Vui lòng nhập số nguyên từ 1 đến 9!");
                scanner.nextLine(); // Xóa đầu vào không hợp lệ
                choice = -1;
            }

            // Dừng màn hình để xem kết quả
            if (choice != 9) {
                System.out.print("\n⏎ Nhấn Enter để tiếp tục...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.run();
    }
}