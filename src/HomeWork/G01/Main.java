package HomeWork.G01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double accountA = 1000000.0;
        double withDraw = 0;
            System.out.println("Tài Khoản A: "+accountA);
            System.out.print("Nhập số tiền cần rút ( 0 Thoát ): ");
            try {
                withDraw = Double.parseDouble(scanner.next());
                accountA = accountA - withDraw;
                if (withDraw > accountA) {
                    System.err.println("“Lỗi: Số tiền rút vượt quá số dư!”");
                }
                if (accountA - withDraw < 50000.0){
                    System.err.println("“Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!”");
                    System.err.println("Rút tiền không hợp lệ!");
                }
            } catch (NumberFormatException e) {
                System.err.println("“Lỗi: Vui lòng nhập một số hợp lệ!”");
            }

        System.out.println("Số tiền đã rút: "+withDraw);
        System.out.println("Số dư còn lại: "+accountA);
    }
}
