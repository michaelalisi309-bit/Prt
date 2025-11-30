package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println(hello());
        System.out.println(info());
    }

    public static String hello() {
        return "Hello World From branch A !";
    }

    public static String info() {
        return "Information modified by branch B  .";
    }
}
