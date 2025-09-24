package utils;

import java.util.List;
import java.util.Map;

public class SharedData {
    private static List<Map<String, String>> userData;

    public static void setUserData(List<Map<String, String>> data) {
        userData = data;
    }

    public static List<Map<String, String>> getUserData() {
        return userData;
    }
}
