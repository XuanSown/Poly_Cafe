package poly.cafe.util;

import poly.cafe.entity.User;

public class XAuth {
    public static User user = null;
    
    public static void clear() {
        user = null;
    }
    
    public static boolean isLogin() {
        return user != null;
    }
}
