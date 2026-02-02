public class BT1 {
    static class Student {
        private String id;
        private String name;

        public static int totalStudent = 0;

        public Student(String id, String name) {
            this.id = id;
            this.name = name;

            totalStudent++;
        }

        public void displayStudentInfo() {
            System.out.println("Mã SV: " + id + " | Tên SV: " + name);
        }

        public static void displayTotal() {
            System.out.println("TỔNG SỐ SINH VIÊN HIỆN CÓ: " + totalStudent);
        }
    }

    public static void main(String[] args) {
        Student sv1 = new Student("SV001", "Bùi Đức Lợi");
        sv1.displayStudentInfo();
        Student.displayTotal();

        Student sv2 = new Student("SV002", "Trần Thị Bình");
        sv2.displayStudentInfo();
        Student.displayTotal();

        Student sv3 = new Student("SV003", "Lê Văn Cường");
        sv3.displayStudentInfo();

        Student.displayTotal();
    }
}