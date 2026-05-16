package lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringUtilsTest {

    @Test
    @DisplayName("Empty string stays empty")
    void reverse_empty() {
        assertEquals("", StringUtils.reverse(""));
    }

    @Test
    @DisplayName("Single char stays same")
    void reverse_singleChar() {
        assertEquals("a", StringUtils.reverse("a"));
    }

    @Test
    @DisplayName("ASCII string reversed")
    void reverse_ascii() {
        assertEquals("cba", StringUtils.reverse("abc"));
    }

    @Test
    @DisplayName("Unicode string reversed")
    void reverse_unicode() {
        assertEquals("界世好你", StringUtils.reverse("你好世界"));
    }

    @Test
    @DisplayName("null returns null")
    void reverse_null() {
        assertNull(StringUtils.reverse(null));
    }
}
