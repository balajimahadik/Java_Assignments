package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Even or Odd

        System.out.println("\n===== Even or Odd =====");

        System.out.print("Enter limit: ");
        int limit = sc.nextInt();

        for (int i = 1; i <= limit; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " is Even");
            } else {
                System.out.println(i + " is Odd");
            }
        }


        // 2. Table Print

        System.out.println("\n===== Table Print =====");

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }


        // 3. Sum of Numbers

        System.out.println("\n===== Sum of Numbers =====");

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }

        System.out.println("Sum = " + sum);


        // 4. Grade System

        System.out.println("\n===== Grade System =====");

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        for (int i = 1; i <= students; i++) {

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid Marks");
            } else if (marks >= 90) {
                System.out.println("Grade A+");
            } else if (marks >= 75) {
                System.out.println("Grade A");
            } else if (marks >= 60) {
                System.out.println("Grade B");
            } else if (marks >= 40) {
                System.out.println("Grade C");
            } else {
                System.out.println("Fail");
            }
        }


        // 5. Greeting

        System.out.println("\n===== Greeting =====");

        System.out.print("Enter number of people: ");
        int people = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= people; i++) {

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.println("Hello, " + name + "!");
        }


        // 6. Calculator using Switch Statement

        System.out.println("\n===== Calculator =====");

        int choice;

        do {
            System.out.println("""
                    1. Addition
                    2. Subtraction
                    3. Multiplication
                    4. Division
                    5. Exit
                    """);

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 5) {
                break;
            }

            if (choice < 1 || choice > 4) {
                System.out.println("Invalid Choice");
                continue;
            }

            System.out.print("Enter first number: ");
            double a = sc.nextDouble();

            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            switch (choice) {

                case 1:
                    System.out.println("Addition = " + (a + b));
                    break;

                case 2:
                    System.out.println("Subtraction = " + (a - b));
                    break;

                case 3:
                    System.out.println("Multiplication = " + (a * b));
                    break;

                case 4:
                    if (b != 0) {
                        System.out.println("Division = " + (a / b));
                    } else {
                        System.out.println("Cannot divide by zero");
                    }
                    break;
            }

        } while (choice != 5);

        sc.close();
    }
}