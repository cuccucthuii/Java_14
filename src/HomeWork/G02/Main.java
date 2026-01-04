package HomeWork.G02;

import java.util.*;

public class Main {
    public static void main(String[] args) throws InvalidPhoneNumberLengthException {
        Scanner scanner = new Scanner(System.in);
        List<String> listPhoneNumberValid = new ArrayList<>();
        Map<String, String> listPhoneNumberInvalid = new LinkedHashMap<>();

        System.out.println("Nhập vào list số điện thoại phân tách bởi dấu ( , ): ");
        String phoneNumber = scanner.nextLine();

        String[] phoneNumberSplit = phoneNumber.split(",");

        for (String s : phoneNumberSplit) {
            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(s);
                listPhoneNumberValid.add(s);
            } catch (InvalidPhoneNumberLengthException e) {
                listPhoneNumberInvalid.put(s, e.getMessage());
            }
        }

        System.out.println("Số điện thoại hợp lệ: ");
        for (String s : listPhoneNumberValid) {
            System.out.println(s);
        }
        System.out.println("Số điện thoại không hợp lệ: ");
        for (Map.Entry<String, String> entry : listPhoneNumberInvalid.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
