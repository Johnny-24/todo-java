package utils;

import java.util.List;

public class Utils {
    public static boolean isNoEmptyList(List<String> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Список пуст");
            System.out.println();
            return false;
        }
        return true;
    }
}