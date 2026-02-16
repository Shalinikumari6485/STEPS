package Practiceproblem;

import java.util.Scanner;

public class Division {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter value for a: ");
            int a = sc.nextInt();

            System.out.print("Enter value for b: ");
            int b = sc.nextInt();

            int c = a / b;
            int d = a % b;
            System.out.println("Quotient: " +c);
            System.out.println("Remainder: " +d);
        }
    }

