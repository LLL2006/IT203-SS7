public class BT4 {
    static class ClassRoom {
        private String studentName;

        public static double classFund = 0;

        public ClassRoom(String studentName) {
            this.studentName = studentName;
        }

        public void contribute(double amount) {
            if (amount > 0) {
                classFund += amount;
                System.out.println(studentName + " vừa đóng góp: " + amount + " VNĐ");
            }
        }

        public static void showFund() {
            System.out.println("TỔNG QUỸ LỚP HIỆN TẠI: " + classFund + " VNĐ");
        }
    }

    public static void main(String[] args) {
        ClassRoom sv1 = new ClassRoom("Bùi Đức Lợi");
        ClassRoom sv2 = new ClassRoom("Trần Thị Bình");
        ClassRoom sv3 = new ClassRoom("Lê Văn Cường");

        sv1.contribute(50000);
        sv2.contribute(100000);
        sv3.contribute(20000);

        ClassRoom.showFund();

        sv1.contribute(30000);

        ClassRoom.showFund();
    }
}