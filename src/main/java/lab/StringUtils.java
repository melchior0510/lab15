package lab;

/**
 * String-тэй ажиллах туслах утга.
 *
 * Lab15 — Даалгавар 2-т `reverse` функц өөрөө нэмэх болно.
 */
public final class StringUtils {

    private StringUtils() {
        // util class
    }

    /**
     * Хоосон болон null-ийг шалгах.
     */
    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    /**
     * Үгийн эхний үсгийг том болгох (бусад нь хэвээр).
     */
    public static String capitalize(String s) {
        if (isBlank(s)) {
            return s;
        }
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    // Даалгавар 2: Өгсөн мөрийн тэмдэгтүүдийн дарааллыг эргүүлнэ.
    public static String reverse(String s) {
        if (s == null) {
            return null;
        }
        int len = s.length();
        if (len <= 1) {
            return s;
        }
        StringBuilder sb = new StringBuilder(len);
        for (int i = len - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}
