package HomeWork.K02;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        int non = 0;
        while (true) {
            System.out.println("Nhập vào chuỗi cần chuyển (Exit để thoát!): ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            try{
                int n = Integer.parseInt(input);
                list.add(n);
            }catch (NumberFormatException e){
                System.err.println("Không phải số nguyên không thể chuyển chuỗi!");
                non++;
            }catch (Exception e){
                System.err.println("Có lỗi không xác định!");
            }
        }
        System.out.println("Số chuỗi hợp lệ: "+list.size());
        System.out.println("Số chuỗi không hợp lệ: "+non);
        System.out.println("Danh sách số nguyên hợp lệ");
        for (Integer n : list) {
            System.out.print(n + " ");
        }
    }
}
