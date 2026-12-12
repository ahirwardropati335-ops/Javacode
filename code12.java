package Javacode;

import java.util.Scanner;

public class code12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //program to change the octal number to binary number
        System.out.println("Enter the octal number: ");
        int octal = sc.nextInt();
        System.out.println("Binary equivalent: " + Integer.toBinaryString(octal));
    }
    
}
