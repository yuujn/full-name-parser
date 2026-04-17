package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter a name in one of these formats...");
        System.out.println("first last");
        System.out.println("first middle last");
        System.out.print("Full name: ");
        String fullName = scan.nextLine().trim();
        String[] names = fullName.split(" ");
        switch (names.length) {
            case 2 -> {
                System.out.printf("First name: %s%n", names[0]);
                System.out.println("Middle name: (none)");
                System.out.printf("Last name: %s%n", names[1]);
            }
            case 3 -> {
                System.out.printf("First name: %s%n", names[0]);
                System.out.printf("Middle name: %s%n", names[1]);
                System.out.printf("Last name: %s%n", names[2]);
            }
            default -> {
                System.out.println("Invalid name format. Exiting.");
            }
        }
    }
}
