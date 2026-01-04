package HomeWork.G02;

public class InvalidPhoneNumberLengthException extends Exception {
    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    public static void validatePhoneNumber(String phoneNumber) throws InvalidPhoneNumberLengthException {
        if (phoneNumber.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Số điện thoại không thể chứa khoảng trắng!");
        }
        if (phoneNumber.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Độ dài của số điện thoại không hợp lệ!");
        }

        if (!phoneNumber.matches("^\\d+$")) {
            throw new InvalidPhoneNumberLengthException("Số điện thoại chỉ được chứa ký tự số!");
        }


    }
}
