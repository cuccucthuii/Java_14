package HomeWork.K01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhập vào số nguyên tố cần kiểm tra: ");
        int n = 0;
        boolean isFound = false;

        do {
            try {
                n = Integer.parseInt(scanner.nextLine());
                if (n < 2) {
                    System.err.println("Vui lòng nhập số lớn hơn 1");
                }else{
                    isFound = true;
                    break;
                }

            } catch (NumberFormatException e) {
                System.err.println("Số nhập vào phải là 1 số nguyên hợp lệ! Nhập lại");
            } catch (Exception e) {
                System.err.println("Có lỗi xảy ra!");
            }
        } while (true);

        if (isFound) {
            if (checkNumber(n)) {
                System.out.println("Số " + n + " là số nguyên tố");
            } else {
                System.out.println("Số " + n + " không phải là số nguyên tố!");
            }
        }
    }

    public static boolean checkNumber(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
