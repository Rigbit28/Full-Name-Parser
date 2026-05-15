package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Name
        System.out.print("Please Enter Name");

        // TRIMM
        String name = scanner.nextLine();

        // Split the array
        String[] parts = name.split(" ");

        // Name checker thingy
        if (parts.length == 3) {
            System.out.println("First Name" + parts[0]);
            System.out.println("Middle Name" + parts[1]);
            System.out.println("Last Name" + parts[2]);

        } else if (parts.length == 2) {
            System.out.println("First Name" + parts[0]);
            System.out.println("Middle Name ");
            System.out.println("last Name" + parts[1]);

            if (name.contains(",")) {
                (parts[2])
            } else {
                System.out.println();
            }
            System.err.println("You can only print 4 things");
            System.exit(-1);
        }
    }
}



