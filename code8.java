package Javacode;

import java.util.Scanner;

public class code8 {
    public static void main(String[] args) {
        //program to find smallest of three numbers using in-built function by taking input from user
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = sc.nextInt();
        System.out.print("Enter the third number: ");
        int c = sc.nextInt();
        int smallest = Math.min(Math.min(a, b), c);
        System.out.println("The smallest number is: " + smallest);
    }
    
}
