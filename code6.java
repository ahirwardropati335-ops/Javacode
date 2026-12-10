package Javacode;

public class code6 {
    public static void main(String[] args) {
        //program to find the smallest of three numbers
        int a = 10;
        int b = 20;
        int c = 30;
        int smallest;
        if(a<b && a<c) {
            smallest = a;
        }
        else if(b<a && b<c) {
            smallest = b;
        }
        else{
            smallest = c;
        }
        System.out.println("The smallest number is: " + smallest);
    }
    
}
