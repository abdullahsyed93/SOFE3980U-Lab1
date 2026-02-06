package com.ontariotechu.sofe3980U;

public class BinaryCalculator {

    public static void main(String[] args) {

        // Check argument count
        if (args.length != 3) {
            System.out.println("Usage: java BinaryCalculator <binary1> <operation> <binary2>");
            return;
        }

        String b1 = args[0];
        String op = args[1];
        String b2 = args[2];

        Binary binary1 = new Binary(b1);
        Binary binary2 = new Binary(b2);

        // Validate binaries
        if (binary1.getValue().equals("0") && !b1.equals("0")) {
            System.out.println("Invalid first binary number");
            return;
        }
        if (binary2.getValue().equals("0") && !b2.equals("0")) {
            System.out.println("Invalid second binary number");
            return;
        }

        switch (op) {
            case "+":
                Binary sum = Binary.add(binary1, binary2);
                System.out.println(sum.getValue());
                break;

            case "&":
                System.out.println(Binary.andBinary(b1, b2));
                break;

            case "|":
                System.out.println(Binary.orBinary(b1, b2));
                break;

            case "^":
                System.out.println(Binary.xorBinary(b1, b2));
                break;

            default:
                System.out.println("Invalid operator. Use +, &, |, ^");
        }
    }
}
