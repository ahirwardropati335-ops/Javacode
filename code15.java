package Javacode;

import java.util.Scanner;

public class code15 {
  public static void main(String[] args) {
    //program to change binary number to octal number
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a binary number: ");
    String binaryString = sc.nextLine();
    int decimal = Integer.parseInt(binaryString, 2);
    System.out.println("Octal equivalent: " + Integer.toOctalString(decimal));
  }  
    
}
