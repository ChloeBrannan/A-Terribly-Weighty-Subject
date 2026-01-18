package org.example;

import java.util.Scanner;

public class Converter {

    public String toPounds(int totalOunces) {

        double lbsDecimal = totalOunces / 16.0; //double to make it so you can do decimals

// adding the string to add a if else for changing lbs and lb
        return String.format("%.4f", lbsDecimal) + " " + "lbs";
    }


    public String toPoundsAndOunces(int totalOunces) {
        int lbs = totalOunces / 16; //quick math
        int oz = totalOunces % 16;

        return lbs + " " + "lbs" + " " + oz + " oz"; //more formating
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Converter myConverter = new Converter();


        System.out.println("Welcome to the ounce to pound converter");
        System.out.println();


        System.out.print("Please enter the amount of ounces you wish to convert: ");
        int input = scanner.nextInt();


        System.out.println("Thank you! Converting ounces to pounds please wait till completed.");
        System.out.println();


        int p = input / 16; //changing ounces to pounds with a simple math problem
        int o = input % 16;
        double d = input / 16.0;



        System.out.println(input + " oz is equivalent to " + p + " " + "lbs" + " and " + o + " oz.");
        System.out.println(input + " oz is equivalent to " + d + " lbs."); //formating for the output


        System.out.println();
        System.out.println("Thank you! Have a day"); // the ending statment

        scanner.close();
    }
}
// I failed 2 of the test but you said we did not need to make a change with the lb and lbs do I need to change this?
//did the extra credit even though you said we could skip it