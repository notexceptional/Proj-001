package auth;

import util.FileUtil;
import util.PasswordUtil;

public class AuthService {

    public User login(String username, String password) {

        for (String line : FileUtil.read("users.csv")) {
            String[] p = line.split(",");
            if (p[0].equals(username)
                    && p[1].equals(PasswordUtil.hash(password))) {
                return new User(username, Role.valueOf(p[2]));
            }
        }
        return null;
    }
}
