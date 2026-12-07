package org.group5;

import java.util.Scanner;

public class Q2 {

// Extract Digits 
    public static String filterDigits(String str) {
        
        String digits = "";

        for (int i = 0; i < str.length(); i++) { 

            char ch = str.charAt(i);

            if (Character.isDigit(ch)) {
                digits = digits + ch;
            } 

        }// for loop end
        
        return digits;
    }// function end
// Resources:https://youtu.be/l0bNN2qMatQ?si=G9C-C_qF60Qv-2gu
    

// The Next Larger Code
public static String getNextLarger(String num) {
    int i = num.length() - 2;
    int j = num.length() - 1;


    for (; i >= 0 && num.charAt(i + 1) < num.charAt(i); i--) {
    }

    
    if(i < 0){
    return "None";
    }

    for (; num.charAt(i) > num.charAt(j); j--) {
    }

    String result = "";

   for (int position = 0; position < num.length(); position++) {
        if (position < i) {
            result = result + num.charAt(position);
        } else if (position == i) {
            result = result + num.charAt(j);
        } else if (position == j) {
            result = result + num.charAt(i);
        } else {
            result = result + num.charAt(position);
        }
    }

    return reverse(result, i + 1, result.length() - 1);
}// function end

// The Previous Smaller Code
public static String getPreviousSmaller(String num) {
    int i = num.length() - 2;
    int j = num.length() - 1;

    for (; i >= 0 && num.charAt(i + 1) > num.charAt(i); i--) {
    }
    
    if(i < 0){
    return "None";
    }

    for (; num.charAt(i) < num.charAt(j); j--) {
    }
// loop will stop until left bigger than right

    String result = "";

   for (int position = 0; position < num.length(); position++) {
        if (position < i) {
            result = result + num.charAt(position);
        } else if (position == i) {
            result = result + num.charAt(j);
        } else if (position == j) {
            result = result + num.charAt(i);
        } else {
            result = result + num.charAt(position);
        }
    }

    return reverse(result, i + 1, result.length() - 1);
}// function end


// Reverses part of a String
public static String reverse(String str, int left, int right) {
    String result = "";

    for (int i = 0; i < left; i++) {
        result = result + str.charAt(i);
    }

    for (int i = right; i >= left; i--) {
        result = result + str.charAt(i);
    }

    for (int i = right + 1; i < str.length(); i++) {
        result = result + str.charAt(i);
    }

    return result;
}

// Calculates the factorial of a number
public static long factorial(int number) {
    long facresult = 1;

    for (int i = 2; i <= number; i++) {
        facresult = facresult * i;
    }

    return facresult;
}

// Counts the number of different arrangements
public static long countArrangements(String num) {
    long arrangements = factorial(num.length());

    for (int digit = 0; digit <= 9; digit++) {
        int count = 0;

        for (int i = 0; i < num.length(); i++) {
            if (num.charAt(i) == (char) (digit + '0')) {
                count++;
            }
        }

        arrangements = arrangements / factorial(count);
    }

    return arrangements;
}

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter code: ");
    String code = input.nextLine();

    String digits = filterDigits(code);

    if (digits.length() == 0) {
        System.out.println("No digits found.");
    } else if (digits.length() > 20) {
        System.out.println("Code too long (maximum 20 digits).");
    } else {
        System.out.println("Digits only: " + digits);
        System.out.println("Next larger code: " + getNextLarger(digits));
        System.out.println("Previous smaller code: "
                + getPreviousSmaller(digits));
        System.out.println("Total arrangements: "
                + countArrangements(digits));
    }

    input.close();
}// main end
}// public class q2 end
