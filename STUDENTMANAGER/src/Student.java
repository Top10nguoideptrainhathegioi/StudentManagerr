import java.io.Serializable;

class Student implements Comparable<Student>, Serializable {
    private int studentId;        // ID tự động tăng
    private String studentCode;   // Mã sinh viên (do người dùng nhập, duy nhất)
    private String name;
    private int age;
    private String major;

    public Student(int studentId, String studentCode, String name, int age, String major) {
        this.studentId = studentId;
        this.studentCode = studentCode.toUpperCase(); // Chuyển thành chữ hoa
        this.name = name;
        this.age = age;
        this.major = major;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode.toUpperCase();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Mã SV: %-10s | Tên: %-20s | Tuổi: %-3d | Ngành: %-15s",
                studentId, studentCode, name, age, major);
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.studentId, other.studentId);
    }

    // Phương thức để hiển thị thông tin chi tiết
    public String getDetailInfo() {
        return "════════════════════════════════════════\n" +
                "THÔNG TIN CHI TIẾT SINH VIÊN\n" +
                "════════════════════════════════════════\n" +
                "• ID: " + studentId + "\n" +
                "• Mã sinh viên: " + studentCode + "\n" +
                "• Họ và tên: " + name + "\n" +
                "• Tuổi: " + age + "\n" +
                "• Ngành học: " + major + "\n" +
                "════════════════════════════════════════";
    }
}