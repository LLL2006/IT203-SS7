package BTTH;

public class BTTH {
    public static void main(String[] args) {
        Student.showTotalStudent();

        Student sv1 = new Student("B26001", "Bùi Đức Lợi");
        Student sv2 = new Student("B26002", "Trần Thị Bình");
        Student sv3 = new Student("B26003", "Nguyễn Văn An");

        System.out.println("\nThông tin chi tiết:");
        sv1.displayInfo();
        sv2.displayInfo();
        sv3.displayInfo();

        System.out.println("\nCập nhật hệ thống:");
        Student.showTotalStudent();
    }
}
