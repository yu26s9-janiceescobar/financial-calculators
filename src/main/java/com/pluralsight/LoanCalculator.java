package com.pluralsight;
import java.util.*;
public class LoanCalculator
{
    public static void mortgageCalc(Scanner scanner)
    {
        System.out.println("Enter Total Amount of Loan: ");
        double principal = scanner.nextDouble();

        System.out.println("Enter Interest rate (Percentage): ");
        double interestPercent = scanner.nextDouble();

        System.out.println("Length of Loan (in years): ");
        double years = scanner.nextDouble();

        double monthlyInterest = percentToDecimal(interestPercent) / 12;
        double monthlyPay = (principal * (monthlyInterest * Math.pow(1 + monthlyInterest, 12 * years))) / (Math.pow(1 + monthlyInterest, 12 * years) - 1);
        double totalInterest = (monthlyPay * years * 12) - principal;
        System.out.printf("A %,.2f loan at " +
                "%,.3f%% interest for " +
                "%,.0f years would have a " +
                "$%,.2f/monthly payment with a " +
                "total interest of $%,.2f.", principal, interestPercent, years, monthlyPay, totalInterest);
    }

    public static void futureCalc(Scanner scanner){
        System.out.println("Enter Deposit Amount: ");
        double principal = scanner.nextDouble();

        System.out.println("Enter Interest rate: ");
        double interestPercent = scanner.nextDouble();

        System.out.println("Enter Number of Years: ");
        double years = scanner.nextDouble();

        double interestDecimal = percentToDecimal(interestPercent);
        double totalAmount = principal * Math.pow(1 + interestDecimal / 365, 365 * years);
        double interestEarned = totalAmount - principal;
        System.out.printf("If you deposit $%,.2f in a CD that earns %,.2f%% interest and matures in %,.0f years, your CD's ending " +
                "balance will be $%,.2f and you would have earned $%,.2f in interest.", principal, interestPercent, years, totalAmount, interestEarned);
    }

    public static void presentCalc(Scanner scanner){
        System.out.println("Enter Monthly Payout: ");
        double monthlyPayout = scanner.nextDouble();

        System.out.println("Enter Expected Interest rate: ");
        double interestPercent = scanner.nextDouble();

        System.out.println("Enter Years to pay out: ");
        double years = scanner.nextDouble();

        double monthlyInterest = percentToDecimal(interestPercent) / 12;

        double presentVal = monthlyPayout * (Math.pow(1 + monthlyInterest, years * 12) - 1) / (monthlyInterest * Math.pow(1 + monthlyInterest, years * 12));
        System.out.printf("To fund an annuity that pays $%,.2f monthly " +
                "for %,.0f years and " +
                "earns an expected %,.2f%% interest," +
                "you would need to invest $%,.2f today.", monthlyPayout, years, interestPercent, presentVal);
    }
    /* Converts number percentage to a decimal*/
    public static double percentToDecimal (double percent)
    {
        return percent / 100;
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("---Loan Calculator---" +
                "\nOptions:" +
                "\n1. Mortgage Calculator" +
                "\n2. Future Value Calculator" +
                "\n3. Present Value Calculator");
        int option = scanner.nextInt();

       switch (option)
       {
           case 1:
               mortgageCalc(scanner);
               break;
           case 2:
               futureCalc(scanner);
               break;
           case 3:
               presentCalc(scanner);
               break;
           default:
               System.out.println("Not a Valid Option. Try Again.");
       }
    }

}
