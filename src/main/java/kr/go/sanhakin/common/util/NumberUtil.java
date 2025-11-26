package kr.go.sanhakin.common.util;

public class NumberUtil {
    public static Integer toInt(Object o) {
        if (o == null) return null;
        return Integer.parseInt(o.toString());
    }
}
