package Javacode;

import java.util.Scanner;

public class code13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //program to change the hexadecimal number to binary number
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.nextLine();
        int decimal = Integer.parseInt(hex, 16);
        System.out.println("Binary equivalent: " + Integer.toBinaryString(decimal));
    }

}
