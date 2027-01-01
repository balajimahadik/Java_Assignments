import java.util.Scanner;

public class Basic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        /* program-1 Accepet number from user and check it is positive,negative or zero
        System.out.print("Enter a number: ");
        int number=sc.nextInt();

        if(number<0){
            System.out.println("Number is Negative");
        }else if(number>0){
            System.out.println("Number is Positive");
        }else{
            System.out.println("Number is Zero");
        } */

        /* program-2 Accept number from user check it is odd or even

        System.out.print("Enter a number: ");
        int number=sc.nextInt();

        String result= (number % 2 == 0) ? "even" : "odd" ;

        System.out.printf( result);




        //program-3 Accept two  numbers from user check which is greater

        System.out.print("Enter the first number: ");
        int a=sc.nextInt();
        System.out.print("Enter the second number: ");
        int b=sc.nextInt();

        String result=(a>b) ? "a" : "b" ;

        System.out.println(result);



        // program-4  Accept age and check voting eligibility.

        System.out.println("Enter Age ");
        int  age=sc.nextInt();

        if(age >= 18){
            System.out.println("You are  Elligible for voting");
        }else{
            System.out.println("You are not elligible for voting");
        }



        // program-5  Accept age and check voting eligibility.

        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        switch (marks >= 35 ? 1 : 0) {
            case 1:
                System.out.println("Pass");
                break;

            case 0:
                System.out.println("Fail");
                break;
        }

        // program-6  Accept a year and check whether it is a leap year.

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        switch ((year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0) ? 1 : 0) {

            case 1:
                System.out.println(year + " is a Leap Year");
                break;

            case 0:
                System.out.println(year + " is not a Leap Year");
                break;
        }

  // Program-7 Accept three numbers and find the greatest.

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        int greatest = (a > b && a > c) ? a : (b > c ? b : c);

        System.out.println("Greatest number is: " + greatest);


        // Program-8 Accept marks and display the appropriate grade.

        System.out.print("\nEnter marks: ");
        int marks = sc.nextInt();

        switch (marks / 10) {
            case 10:
            case 9:
                System.out.println("Grade A");
                break;

            case 8:
                System.out.println("Grade B");
                break;

            case 7:
                System.out.println("Grade C");
                break;

            case 6:
                System.out.println("Grade D");
                break;

            case 5:
                System.out.println("Grade E");
                break;

            default:
                System.out.println("Fail");
        }


        // Program-9 Accept a character and check vowel or consonant.

        System.out.print("\nEnter a character: ");
        char ch = sc.next().charAt(0);

        switch (Character.toLowerCase(ch)) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Vowel");
                break;

            default:
                System.out.println("Consonant");
        }


        // Program-10 Check whether a number is divisible by 5 and 11.

        System.out.print("\nEnter a number: ");
        int num = sc.nextInt();

        switch ((num % 5 == 0 && num % 11 == 0) ? 1 : 0) {
            case 1:
                System.out.println("Divisible by both 5 and 11");
                break;

            case 0:
                System.out.println("Not divisible by both 5 and 11");
                break;
        }


        // Program-11 Accept age and salary and check loan eligibility.

        System.out.print("\nEnter age: ");
        int age = sc.nextInt();

        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        switch ((age >= 21 && salary >= 25000) ? 1 : 0) {
            case 1:
                System.out.println("Eligible for Loan");
                break;

            case 0:
                System.out.println("Not Eligible for Loan");
                break;
        }


        // Program-12 Create a calculator using switch.

        System.out.print("\nEnter first number: ");
        double x = sc.nextDouble();

        System.out.print("Enter second number: ");
        double y = sc.nextDouble();

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Addition = " + (x + y));
                break;

            case 2:
                System.out.println("Subtraction = " + (x - y));
                break;

            case 3:
                System.out.println("Multiplication = " + (x * y));
                break;

            case 4:
                if (y != 0) {
                    System.out.println("Division = " + (x / y));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid choice");
        }


        // Program-13 Accept month number and display number of days.

        System.out.print("\nEnter month number (1-12): ");
        int month = sc.nextInt();

        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31 Days");
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("30 Days");
                break;

            case 2:
                System.out.println("28 Days");
                break;

            default:
                System.out.println("Invalid Month");
        }


        // Program-14 Accept electricity units and display consumption category.

        System.out.print("\nEnter electricity units: ");
        int units = sc.nextInt();

        switch (units / 100) {
            case 0:
                System.out.println("Low Consumption");
                break;

            case 1:
            case 2:
                System.out.println("Medium Consumption");
                break;

            case 3:
            case 4:
                System.out.println("High Consumption");
                break;

            default:
                System.out.println("Very High Consumption");
        }


        // Program-15 Accept username and password and validate login.

        System.out.print("\nEnter username: ");
        String username = sc.next();

        System.out.print("Enter password: ");
        String password = sc.next();

        switch ((username.equals("admin") &&
                 password.equals("12345")) ? 1 : 0) {

            case 1:
                System.out.println("Login Successful");
                break;

            case 0:
                System.out.println("Invalid Username or Password");
                break;
        }

        16. Create an ATM withdrawal eligibility program.

         Check whether the PIN is correct.

         Check whether the withdrawal amount is positive.

         Check whether sufficient balance is available.

         Display the remaining balance.

         Program-16: Create an ATM withdrawal eligibility program.
        Check whether the PIN is correct.
        Check whether the withdrawal amount is positive.
        Check whether sufficient balance is available.
        Display the remaining balance.

        int balance = 10000;
        int correctPin = 1234;

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (pin == correctPin) {
            System.out.print("Enter withdrawal amount: ");
            int amount = sc.nextInt();

            if (amount > 0 && amount <= balance) {
                balance = balance - amount;
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance: " + balance);
            }
            else if (amount <= 0) {
                System.out.println("Invalid Amount");
            }
            else {
                System.out.println("Insufficient Balance");
            }
        }
        else {
            System.out.println("Incorrect PIN");
        }


        Program-17: Create an online shopping discount program.
        Bill below Rs.1,000: No discount.
        Rs.1,000-Rs.4,999: 5% discount.
        Rs.5,000-Rs.9,999: 10% discount.
        Rs.10,000 and above: 15% discount.

        System.out.print("\nEnter bill amount: ");
        double bill = sc.nextDouble();

        switch (bill >= 10000 ? 1 : bill >= 5000 ? 2 :
                bill >= 1000 ? 3 : bill >= 0 ? 4 : 0) {

            case 1:
                System.out.println("15% Discount");
                System.out.println("Final Bill: " + (bill * 0.85));
                break;

            case 2:
                System.out.println("10% Discount");
                System.out.println("Final Bill: " + (bill * 0.90));
                break;

            case 3:
                System.out.println("5% Discount");
                System.out.println("Final Bill: " + (bill * 0.95));
                break;

            case 4:
                System.out.println("No Discount");
                System.out.println("Final Bill: " + bill);
                break;

            default:
                System.out.println("Invalid Bill Amount");
        }


        Program-18: Create a movie ticket pricing program.
        Age below 5: Free.
        Age 5-12: Rs.100.
        Age 13-59: Rs.200.
        Age 60 and above: Rs.120.

        System.out.print("\nEnter age: ");
        int age = sc.nextInt();

        if (age < 0) {
            System.out.println("Invalid Age");
        }
        else if (age < 5) {
            System.out.println("Ticket Free");
        }
        else if (age <= 12) {
            System.out.println("Ticket Price: Rs.100");
        }
        else if (age <= 59) {
            System.out.println("Ticket Price: Rs.200");
        }
        else {
            System.out.println("Ticket Price: Rs.120");
        }


        Program-19: Create a parking fee calculator.
        First 2 hours: Rs.30.
        3-5 hours: Rs.60.
        More than 5 hours: Rs.100.

        System.out.print("\nEnter parking hours: ");
        int hours = sc.nextInt();

        switch (hours > 0 && hours <= 2 ? 1 :
                hours <= 5 && hours > 2 ? 2 :
                hours > 5 ? 3 : 0) {

            case 1:
                System.out.println("Parking Fee: Rs.30");
                break;

            case 2:
                System.out.println("Parking Fee: Rs.60");
                break;

            case 3:
                System.out.println("Parking Fee: Rs.100");
                break;

            default:
                System.out.println("Invalid Parking Hours");
        }


        Program-20: Create an employee performance evaluation program
        based on performance score.
        90-100: Excellent.
        75-89: Very Good.
        60-74: Good.
        40-59: Average.
        Below 40: Needs Improvement.

        System.out.print("\nEnter performance score: ");
        int score = sc.nextInt();

        if (score < 0 || score > 100) {
            System.out.println("Invalid Score");
        }
        else if (score >= 90) {
            System.out.println("Excellent");
        }
        else if (score >= 75) {
            System.out.println("Very Good");
        }
        else if (score >= 60) {
            System.out.println("Good");
        }
        else if (score >= 40) {
            System.out.println("Average");
        }
        else {
            System.out.println("Needs Improvement");
        }

         */


    }
}
