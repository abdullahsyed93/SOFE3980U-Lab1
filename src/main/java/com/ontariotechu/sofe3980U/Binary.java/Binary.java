package com.ontariotechu.sofe3980U;

public class Binary {

    private String value;

    // Constructor
    public Binary(String input) {
        if (input == null || input.isEmpty() || !input.matches("[01]+")) {
            this.value = "0";
        } else {
            this.value = input.replaceFirst("^0+(?!$)", "");
        }
    }

    // Getter
    public String getValue() {
        return value;
    }

    // Convert binary string to decimal
    private static int binaryToDecimal(String s) {
        return Integer.parseInt(s, 2);
    }

    // Convert decimal to binary string
    private static String decimalToBinary(int n) {
        return Integer.toBinaryString(n);
    }

    // ADD
    public static Binary add(Binary a, Binary b) {
        int sum = binaryToDecimal(a.value) + binaryToDecimal(b.value);
        return new Binary(decimalToBinary(sum));
    }

    // AND
    public static String andBinary(String a, String b) {
        return decimalToBinary(binaryToDecimal(a) & binaryToDecimal(b));
    }

    // XOR
public static String xorBinary(String a, String b) {
    return Integer.toBinaryString(
        Integer.parseInt(a, 2) ^ Integer.parseInt(b, 2)
    );
}


    // OR
    public static String orBinary(String a, String b) {
        return decimalToBinary(binaryToDecimal(a) | binaryToDecimal(b));
    }

    // MULTIPLY (REQUIRED BY RUBRIC)
    public static Binary multiply(Binary a, Binary b) {
        int result = binaryToDecimal(a.value) * binaryToDecimal(b.value);
        return new Binary(decimalToBinary(result));
    }
}
