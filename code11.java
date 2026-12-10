package Javacode;

import java.util.Scanner;

public class code11 {
    public static void main(String[] args) {
        //program to find convert a decimal numaber into binary number
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        if(n < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {
            int num = n;
            StringBuilder binary = new StringBuilder();
            while(num > 0) {
                binary.insert(0, num % 2);
                num = num / 2;
            }
            System.out.println("Binary equivalent of " + n + " is: " + binary.toString());
        }
    }
    
}
