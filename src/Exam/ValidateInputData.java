package Exam;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ValidateInputData {
    public static void main(String[] args) {
        /**
         * Nhập thông tin của sinh viên gồm:
         * - Tuổi: số nguyên có giá trị lớn hơn 18
         * - ĐTB: Số thực Float có giá trị trong khoảng từ 0 - 10;
         * - Ngày sinh: Date, có định dạng dd/MM/yyyy
         */
        Scanner scanner = new Scanner(System.in);
        int age = inputAge(scanner);
        float diem = inputDiem(scanner);
        Date date = inputDate(scanner);
    }

    public static int inputAge(Scanner scanner) {
        System.out.println("Nhập tuổi của sinh viên: ");
        do {
            try {
                int age = Integer.parseInt(scanner.nextLine());
                if (age > 18) {
                    return age;
                }
                System.err.println("Tuổi phải lớn hơn 18");
            } catch (Exception e) {
                System.err.println("Tuổi phải là số nguyên, vui lòng nhập lại!");
            }
        } while (true);
    }

    public static float inputDiem(Scanner scanner) {
        System.out.println("NHập vào điểm sinh viên: ");
        do {
            try {
                float diem = Float.parseFloat(scanner.nextLine());
                if (diem >= 0 && diem <= 10) {
                    return diem;
                }
                System.err.println("Điểm phải từ 0 - 10");
            } catch (Exception e) {
                System.out.println("Điểm trung bình phải là số thực! Vui lòng nhập lại");
            }
        } while (true);
    }

    public static Date inputDate(Scanner scanner) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Nhập vào ngày sinh của sinh viên: ");
        do {
            try {
                Date date = sdf.parse(scanner.nextLine());
                return date;
            } catch (ParseException e) {
                System.err.println("Ngày không đúng định dạng!");
            } catch (Exception e) {
                e.printStackTrace();
                System.err.println("Ngày sinh không đúng định dạng! VUi lòng nhập lại.");
            }
        } while (true);
    }
}
