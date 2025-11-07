package utils;

import java.util.Random;

public class PhoneNumberUtil {

    public static String generateRandomPhoneNumber() {
        Random random = new Random();

        // First digit: non-zero (1–9)
        int firstDigit = random.nextInt(9) + 1;

        // Next 9 digits: 0–9
        StringBuilder phoneNumber = new StringBuilder();
        phoneNumber.append(firstDigit);
        for (int i = 0; i < 9; i++) {
            phoneNumber.append(random.nextInt(10));
        }
        return phoneNumber.toString();
    }
}