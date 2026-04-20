package com.pluralsight;

import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your first name, middle initial with a period (if you have one) and last name");
        String fullName = scanner.nextLine().trim();

        int space = fullName.indexOf(" ");
        int period = fullName.indexOf(".");
        String firstName = fullName.substring(0,space).trim();
        String middleName;
        String lastName;

        if(period > -1){
            middleName = fullName.substring(space + 1 ,period+ 1).trim();
            lastName = fullName.substring(period + 2).trim();
            }
        else {
            middleName = "none";
            lastName = fullName.substring(space + 1).trim();
        }

        System.out.println("First name: " + firstName);
        System.out.println("Middle Name: " + middleName);
        System.out.println("Last name: " + lastName);


    }
}
