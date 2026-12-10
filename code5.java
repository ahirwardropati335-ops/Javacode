package Javacode;

import java.util.Scanner;

public class code5 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        //program to find the largest of three numbers From user input
        System.out.print("Enter the first number: ");
        int a = Sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = Sc.nextInt();
        System.out.print("Enter the third number: ");
        int c = Sc.nextInt();
        int largest;
        if(a>b && a>c) {
            largest = a;
        }
        else if(b>a && b>c) {
            largest = b;
        }
        else{
            largest = c;
        }
        System.out.println("The largest number is: " + largest);
    }
}
