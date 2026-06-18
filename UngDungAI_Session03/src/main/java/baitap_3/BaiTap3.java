package baitap_3;

import java.util.Scanner;

public class BaiTap3 {

    // Check if a number is prime
    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        if (num == 2) {
            return true;
        }
        if (num % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập n: ");

        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Lỗi: n phải là số nguyên");
            return;
        }

        if (n < 1) {
            System.out.println("Lỗi: n phải > 0");
            return;
        }

        // Find and print primes
        int count = 0;
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                count++;
                // Print with 7-character width (right-aligned)
                System.out.printf("%7d", i);

                // Print newline after every 20 primes
                if (count % 20 == 0) {
                    System.out.println();
                }
            }
        }

        // Print newline at the end if the last line is not complete
        if (count % 20 != 0) {
            System.out.println();
        }

        System.out.println("\nTổng số nguyên tố từ 1 đến " + n + ": " + count);
    }
}

