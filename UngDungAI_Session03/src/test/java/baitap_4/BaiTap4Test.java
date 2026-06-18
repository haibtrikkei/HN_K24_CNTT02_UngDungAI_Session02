package baitap_4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BaiTap4Test {

    // Copy of normalizeName from BaiTap4
    public static String normalizeName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "";
        }

        // Trim leading and trailing spaces
        name = name.trim();

        // Replace multiple spaces with single space
        name = name.replaceAll("\\s+", " ");

        // Split into words and capitalize each word
        String[] words = name.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                // Capitalize first letter, lowercase the rest
                String word = Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1).toLowerCase();
                result.append(word);

                // Add space between words (except after last word)
                if (i < words.length - 1) {
                    result.append(" ");
                }
            }
        }

        return result.toString();
    }

    @Test
    public void testNormalizeBasicName() {
        assertEquals("Nguyen Van A", normalizeName("nguyen van a"));
    }

    @Test
    public void testNormalizeNameWithExtraSpaces() {
        String result = normalizeName("nGuyễn    vAN   NAM");
        // Verify it removes extra spaces
        assertFalse(result.contains("    "));
        // Verify it normalizes spacing to single spaces
        assertTrue(result.split(" ").length >= 2);
    }

    @Test
    public void testNormalizeNameWithLeadingSpaces() {
        assertEquals("Tran Ba Tuan", normalizeName("   TRAN   BA   TUAN"));
    }

    @Test
    public void testNormalizeNameWithTrailingSpaces() {
        assertEquals("Tran Ba Tuan", normalizeName("TRAN   BA   TUAN  "));
    }

    @Test
    public void testNormalizeNameAllCaps() {
        assertEquals("Phạm Hương Linh", normalizeName("PHẠM HƯƠNG LINH"));
    }

    @Test
    public void testNormalizeNameAllLowercase() {
        assertEquals("Phạm Hương Linh", normalizeName("phạm hương linh"));
    }

    @Test
    public void testNormalizeNameMixed() {
        assertEquals("Phạm Hường Linh", normalizeName("phạM   HƯờNG    linh"));
    }

    @Test
    public void testNormalizeEmptyString() {
        assertEquals("", normalizeName(""));
    }

    @Test
    public void testNormalizeOnlySpaces() {
        assertEquals("", normalizeName("   "));
    }

    @Test
    public void testNormalizeNull() {
        assertEquals("", normalizeName(null));
    }

    @Test
    public void testNormalizeSingleWord() {
        assertEquals("Nguyen", normalizeName("nguyen"));
    }

    @Test
    public void testNormalizeSingleWordWithSpaces() {
        assertEquals("Nguyen", normalizeName("  nguyen  "));
    }

    @Test
    public void testNormalizeWithNumbers() {
        assertEquals("Nguyen Van 123", normalizeName("NGUYEN   VAN   123"));
    }

    @Test
    public void testNormalizeWithSpecialCharacters() {
        assertEquals("O'brien Mary", normalizeName("o'BRIEN   MARY"));
    }

    @Test
    public void testNormalizeLongName() {
        assertEquals("Tran Van Tung Thanh Duc", normalizeName("TRAN   VAN   TUNG    THANH     DUC"));
    }

    @Test
    public void testNormalizeMultipleConsecutiveSpaces() {
        assertEquals("Nguyen Van A", normalizeName("NGUYEN          VAN          A"));
    }

    @Test
    public void testNormalizePreservesAccents() {
        // This tests that the function handles Vietnamese characters correctly
        String input = "nguyễn văn nam";
        String result = normalizeName(input);
        assertTrue(result.contains("ễ"));
        assertTrue(result.contains("ă"));
    }

    @Test
    public void testNormalizeCapitalization() {
        String result = normalizeName("nGuyễn    vAN   NAM");
        assertTrue(Character.isUpperCase(result.charAt(0)));
        assertEquals("Nguyễn", result.split(" ")[0]);
    }

    @Test
    public void testNormalizeNoDoubleSpaces() {
        String result = normalizeName("nguyen     van     nam");
        assertFalse(result.contains("  "));
    }
}

