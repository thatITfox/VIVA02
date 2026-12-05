package org.group5;

import java.util.Scanner;

public class Q6 {

    static boolean isLeapYear(int year){
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true;
        }
        return false;
    }

    static int daysInMonth(int month, int year){
        if (month == 1 || month == 3 || month == 5 || month == 7 ||
                month == 8 || month == 10 || month == 12) {
            return 31;
        } else if(month == 4 || month == 6 || month == 9 || month == 11){
            return 30;
        } else if(month == 2){
            if (isLeapYear(year)) { return 29; }
            else { return 28; }
        }
        return 0;
    }

    static boolean isValidDate(int day, int month, int year){
        if (month >= 1 && month <= 12 &&
                year >= 1900 && year <= 2100 &&
                day >= 1 && day <= daysInMonth(month, year)) {
            return true;
        }
        return false;
    }

    static int dayOfWeek(int day, int month, int year){
        int totaldays = 0;
        for (int y = 1900; y < year; y++) {
            if (isLeapYear(y)) { totaldays += 366; }
            else { totaldays += 365; }
        }
        for (int m = 1; m < month; m++) {
            totaldays += daysInMonth(m, year);
        }
        totaldays += day;

        return totaldays % 7;
    }

    static String getDayName(int dayIndex){
        return switch (dayIndex) {
            case 0 -> "Sunday";
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            default -> "Invalid Day";
        };
    }

    static String getMonthName(int month){
        return switch (month) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> "Invalid Month";
        };
    }

    static int countWeekendDays(int month, int year){
        int totday = daysInMonth(month, year);
        int weekendCount = 0;
        for(int i = 1; i <= totday; i++){
            int look = dayOfWeek(i, month, year);
            if (look == 0 || look == 6) {
                weekendCount++;
            }
        }
        return weekendCount;
    }

    public static void printCalendar(int month, int year, boolean[] filled) {
        int totalDays = daysInMonth(month, year);
        int startDay = dayOfWeek(1, month, year);

        System.out.println("\n      " + getMonthName(month) + " " + year);
        System.out.println("Su  Mo  Tu  We  Th  Fr  Sa");

        for (int i = 0; i < startDay; i++) {
            System.out.print("    ");
        }

        for (int day = 1; day <= totalDays; day++) {
            // "Each day takes 4 characters: day in 2 chars, asterisk if marked, then a space".
            if (filled[day]){
                System.out.printf("%2d* ", day);
            } else {
                System.out.printf("%2d  ", day);
            }

            if ((startDay + day) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean booked[] = new boolean[32];

        int month = 0;
        while (true) {
            System.out.print("Enter month (1-12): ");
            month = in.nextInt();
            if (month >= 1 && month <= 12) break;
            System.out.println("Please enter a number between 1 and 12");
        }

        int year = 0;
        while (true) {
            System.out.print("Enter year (1900-2100): ");
            year = in.nextInt();
            if (year >= 1900 && year <= 2100) break;
            System.out.println("Please enter a year between 1900 and 2100");
        }

        int mday = 0;
        while (true) {
            System.out.print("Enter number of marked days (0-5): ");
            mday = in.nextInt();
            if (mday >= 0 && mday <= 5) break;
            System.out.println("Please enter a number between 0 and 5");
        }

        int[] markedDaysEntered = new int[mday]; // To print them later
        for (int i = 0; i < mday; i++){
            while (true) {
                System.out.printf("Enter marked day %d: ", i + 1);
                int thing = in.nextInt();

                if (!isValidDate(thing, month, year)) {
                    System.out.println("Invalid day for " + getMonthName(month) + " " + year);
                } else if (booked[thing]) {
                    System.out.println("That day is already marked");
                } else {
                    booked[thing] = true;
                    markedDaysEntered[i] = thing;
                    break;
                }
            }
        }
        printCalendar(month, year, booked);

        System.out.println("Days in month: " + daysInMonth(month, year));
        System.out.println("Weekend days: " + countWeekendDays(month, year));

        if (mday > 0) {
            System.out.println("Marked days:");
            for (int i = 0; i < mday; i++) {
                int d = markedDaysEntered[i];
                System.out.println(d + " " + getMonthName(month) + " " + year +
                        " (" + getDayName(dayOfWeek(d, month, year)) + ")");
            }
        }
        in.close();
    }
}