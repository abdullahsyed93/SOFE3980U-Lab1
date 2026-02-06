package com.ontariotechu.sofe3980U;

public class App {
    public static void main(String[] args) {

        Binary b1 = new Binary("101");
        Binary b2 = new Binary("10");

        System.out.println("Binary 1: " + b1.getValue());
        System.out.println("Binary 2: " + b2.getValue());

        Binary sum = Binary.add(b1, b2);
        System.out.println("ADD: " + sum.getValue());

        System.out.println("AND: " + Binary.andBinary(b1.getValue(), b2.getValue()));
        System.out.println("OR:  " + Binary.orBinary(b1.getValue(), b2.getValue()));

        Binary product = Binary.multiply(b1, b2);
        System.out.println("MULTIPLY: " + product.getValue());
    }
}
