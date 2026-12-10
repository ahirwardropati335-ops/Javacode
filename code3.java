package Javacode;

import java.util.Scanner;

public class code3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Prompt the user for input
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        
        int sum = a + b;
        int sub = a - b;
        int multi = a * b;
        int divi = a / b;
        
        System.out.println("Sum: " + sum);
        System.out.println("Sub: " + sub);
        System.out.println("Multi: " + multi);
        System.out.println("Divi: " + divi);
        
        scanner.close();
    }
    
}
