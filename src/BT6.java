public class BT6 {
    static class User {
        private final String id;
        private String username;
        private String password;

        public User(String id, String username, String password) {
            this.id = id;
            this.username = username;
            this.password = password;
        }

        public String getId() { return id; }
        public String getUsername() { return username; }
        public String getPassword() { return password; }

        public void displayInfo() {
            System.out.println("ID: " + id + " | Username: " + username);
        }
    }

    static class UserManager {
        private static User[] userList = new User[100];
        private static int userCount = 0;

        public static void addUser(User user) {
            if (userCount < userList.length) {
                userList[userCount] = user;
                userCount++;
                System.out.println("Đã thêm thành công người dùng: " + user.getUsername());
            } else {
                System.out.println("Hệ thống đầy, không thể thêm!");
            }
        }

        public static User findUserById(String id) {
            for (int i = 0; i < userCount; i++) {
                if (userList[i].getId().equalsIgnoreCase(id)) {
                    return userList[i];
                }
            }
            return null;
        }

        public static void showAllUsers() {
            System.out.println("\nDANH SÁCH NGƯỜI DÙNG");
            for (int i = 0; i < userCount; i++) {
                userList[i].displayInfo();
            }
        }
    }

    public static void main(String[] args) {
        User u1 = new User("U001", "loi_bui", "pass123");
        User u2 = new User("U002", "binh_tran", "abc456");

        UserManager.addUser(u1);
        UserManager.addUser(u2);

        UserManager.showAllUsers();

        User result = UserManager.findUserById("U001");
        if (result != null) {
            System.out.print("Kết quả: ");
            result.displayInfo();
        } else {
            System.out.println("Không tìm thấy");
        }

        // u1.id = "U999"; // Lỗi! Không thể thay đổi biến final
    }
}