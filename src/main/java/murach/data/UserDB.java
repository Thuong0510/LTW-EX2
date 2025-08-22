package murach.data;

import murach.business.User;   // 👈 thêm dòng này

public class UserDB {
    public static void insert(User user) {
        System.out.println("Insert user: " + user.getEmail());
    }
}