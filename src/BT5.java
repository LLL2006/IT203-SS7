public class BT5 {
    static class Config {
        public static final double MAX_SCORE = 10.0;
        public static final double MIN_SCORE = 0.0;
    }

    public static void main(String[] args) {
        double diemCuaLoi = 9.5;

        if (diemCuaLoi <= Config.MAX_SCORE && diemCuaLoi >= Config.MIN_SCORE) {
            System.out.println("Điểm nhập vào hợp lệ: " + diemCuaLoi);
        } else {
            System.out.println("Lỗi: Điểm phải nằm trong khoảng từ "
                    + Config.MIN_SCORE + " đến " + Config.MAX_SCORE);
        }

//        Config.MAX_SCORE = 100.0;
// Hằng số final không thể bị thay đổi sau khi khởi tạo
    }
}
