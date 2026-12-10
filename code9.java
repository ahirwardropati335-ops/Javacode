package Javacode;

public class code9 {
    public static void main(String[] args) {
        //program to initialise a character and display whether it is a lowercase letter, upercase letter or a spaicial letter
        char ch = 'A';
        if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " is a lowercase letter.");
        } else if (ch >= 'A' && ch <= 'Z') {
            System.out.println(ch + " is an uppercase letter.");
        } else {
            System.out.println(ch + " is a special character.");
        }
        
    }
    
}
