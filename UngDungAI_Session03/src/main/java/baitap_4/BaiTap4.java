package baitap_4;

import java.util.Scanner;

public class BaiTap4 {

    /**
     * Normalize a name by:
     * - Removing extra spaces (multiple spaces become single space)
     * - Trimming leading and trailing spaces
     * - Capitalizing first letter of each word, lowercase the rest
     */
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên cần chuẩn hóa: ");
        String input = sc.nextLine();

        String normalized = normalizeName(input);

        if (normalized.isEmpty()) {
            System.out.println("Lỗi: Tên không hợp lệ");
        } else {
            System.out.println("Tên sau khi chuẩn hóa: " + normalized);
        }
    }
}

