package scanner;

import java.util.Scanner;

public class ScannerClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of an animal");
        String name = sc.nextLine();
        System.out.println("Animal Name " + name);
        System.out.println("Enter the age of an animal ");
        var age = sc.nextInt();
        if (age >= 5) {
            System.out.println("Animal is allowed " + age);
        } else {
            System.out.println("Animal is NOT allowed "  + age);
        }
    }
}

