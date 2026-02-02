public class BT3 {
    static class ScoreUtils{
        public static boolean isPassed(double score) {
            return score >= 5.0;
        }

        public static double calculateAverage(double score1, double score2) {
            return (score1 + score2) / 2;
        }

        public static String rank(double average) {
            if (average >= 8.0) return "Giỏi";
            if (average >= 6.5) return "Khá";
            if (average >= 5.0) return "Trung bình";
            return "Yếu";
        }
    }

    public static void main(String[] args) {
        double diemToan = 7.5;
        double diemVan = 4.0;

        double dtb = ScoreUtils.calculateAverage(diemToan, diemVan);
        boolean checkToan = ScoreUtils.isPassed(diemToan);
        boolean checkVan = ScoreUtils.isPassed(diemVan);

        System.out.println("Điểm Toán: " + diemToan + " -> " + (checkToan ? "Đạt" : "Không đạt"));
        System.out.println("Điểm Văn: " + diemVan + " -> " + (checkVan ? "Đạt" : "Không đạt"));
        System.out.println("Điểm trung bình: " + dtb);
        System.out.println("Xếp loại: " + ScoreUtils.rank(dtb));
    }
}
