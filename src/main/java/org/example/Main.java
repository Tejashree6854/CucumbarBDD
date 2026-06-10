package org.example;

public class Main {

    public static void main(String[] args) {  // ✅ correct main method

        System.out.println("Hello World");   // ✅ correct print

        for (int i = 1; i <= 5; i++) {       // ✅ fixed <= symbol
            System.out.println("i = " + i);  // ✅ fixed IO → System.out
        }
    }
}