package baitap_2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BaiTap2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập danh sách email (nhập chuỗi): ");
        String input = sc.nextLine();

        if (input == null || input.trim().isEmpty()) {
            System.out.println("Lỗi: Chuỗi không hợp lệ");
            return;
        }

        // Count total tokens including empty ones: number of delimiters + 1
        int delimCount = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == ';') delimCount++;
        }
        int total = delimCount + 1;

        // Use StringTokenizer to iterate tokens (it skips empty tokens)
        StringTokenizer st = new StringTokenizer(input, ";");
        // Email regex (basic, sufficient for this exercise)
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern emailPattern = Pattern.compile(emailRegex);

        Map<Integer, String> map = new HashMap<>();
        List<String> validList = new ArrayList<>();

        int validCount = 0;

        while (st.hasMoreTokens()) {
            String t = st.nextToken();

            // Trim leading and trailing whitespace
            String trimmed = t.trim();

            // Do not accept empty after trimming
            if (trimmed.isEmpty()) {
                continue; // invalid
            }


            // If contains any spaces inside -> invalid
            if (trimmed.contains(" ")) {
                continue; // invalid
            }

            Matcher m = emailPattern.matcher(trimmed);
            if (m.matches()) {
                validCount++;
                map.put(validCount, trimmed);
                validList.add(trimmed);
            }
        }

        // use map size to ensure map is queried (it stores valid emails keyed from 1)
        validCount = map.size();
        int invalidCount = total - validCount;

        // Sort valid emails alphabetically (A -> Z); duplicates retained
        Collections.sort(validList);

        System.out.println("===== KẾT QUẢ =====");
        System.out.println("Tổng số email nhập vào: " + total);
        System.out.println("Số email hợp lệ: " + validCount);
        System.out.println("Số email không hợp lệ: " + invalidCount);
        System.out.println();
        System.out.println("Email được sắp xếp theo alphabet:");
        for (String e : validList) {
            System.out.println(e);
        }
    }
}

