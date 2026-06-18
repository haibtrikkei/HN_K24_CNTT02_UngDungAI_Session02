package baitap_1;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class BaiTap1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng sản phẩm: ");
        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Lỗi: Số sản phẩm phải >0");
            return;
        }

        if (n <= 0) {
            System.out.println("Lỗi: Số sản phẩm phải >0");
            return;
        }

        List<Double> prices = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.print("Nhập giá sản phẩm thứ " + i + ": ");
            String line = sc.nextLine().trim();
            try {
                double p = Double.parseDouble(line);
                prices.add(p);
            } catch (Exception e) {
                // If invalid number, prompt again for the same index
                System.out.println("Giá không hợp lệ. Vui lòng nhập lại.");
                i--;
            }
        }

        // a. Tổng
        double sum = 0.0;
        for (double p : prices) sum += p;

        // b. Trung bình
        double avg = sum / prices.size();

        // c. Đếm > 1.000.000
        int countGreater = 0;
        // d. Đếm < 100.000
        int countLess = 0;
        for (double p : prices) {
            if (p > 1_000_000.0) countGreater++;
            if (p < 100_000.0) countLess++;
        }

        // e. Sử dụng Set để loại bỏ trùng (giữ thứ tự xuất hiện đầu tiên)
        Set<Double> unique = new LinkedHashSet<>();
        unique.addAll(prices);

        // Format numbers: use grouping for totals/average (commas), up to 2 decimals
        DecimalFormat dfGrouped = (DecimalFormat) DecimalFormat.getNumberInstance(Locale.US);
        dfGrouped.applyPattern("#,###.##");

        // Print results
        System.out.println("\t===== KẾT QUẢ =====");
        System.out.println("Tổng giá trị hàng hóa: " + dfGrouped.format(sum) + " VND");
        System.out.println("Giá trung bình: " + dfGrouped.format(avg) + " VND");
        System.out.println();
        System.out.println("Số sản phẩm có giá > 1.000.000: " + countGreater);
        System.out.println("Số sản phẩm có giá < 100.000: " + countLess);
        System.out.println();
        System.out.println("Danh sách giá sau khi loại bỏ trùng:");

        // Print unique prices: match sample by printing plain numbers (no grouping)
        DecimalFormat dfPlain = new DecimalFormat("#.##");
        for (double p : unique) {
            // If the price is an integer value, print without decimal point
            if (p == (long) p) {
                System.out.println(String.format("%d", (long) p));
            } else {
                System.out.println(dfPlain.format(p));
            }
        }

        System.out.println();
        System.out.println("Số mức giá khác nhau: " + unique.size());
    }
}

