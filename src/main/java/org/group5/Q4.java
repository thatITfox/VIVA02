package org.group5;
import java.util.Scanner;

public class Q4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ask how many salespersons
        System.out.print("Enter number of salespersons: ");
        int count = scanner.nextInt();

        // stop if the number is not allowed
        if (count < 1 || count > 30) {
            System.out.println("Number of salespersons must be between 1 and 30.");
            scanner.close();
            return; // stops the method, sends nothing back
        }

        // two arrays: one for names, one for sales
        String[] names = new String[count];
        double[] sales = new double[count];

        // fill the arrays, one person at a time
        for (int i = 0; i < count; i++) {
            System.out.print("Salesperson " + (i + 1) + " name and sales: ");
            names[i] = scanner.next();
            sales[i] = scanner.nextDouble();
        }

        System.out.println("--- Sales Statistics ---");

        double total = getTotal(sales, count);
        System.out.printf("Total   : RM%.2f%n", total);

        double average = getAverage(sales, count);
        System.out.printf("Average : RM%.2f%n", average);

        double median = getMedian(sales, count);
        System.out.printf("Median  : RM%.2f%n", median);

        int highestIndex = getHighestIndex(sales, count);
        System.out.printf("Highest : RM%.2f (%s)%n", sales[highestIndex], names[highestIndex]);

        int lowestIndex = getLowestIndex(sales, count);
        System.out.printf("Lowest  : RM%.2f (%s)%n", sales[lowestIndex], names[lowestIndex]);

        String[] rankedNames = new String[count];
        double[] rankedSales = new double[count];
        for (int i = 0; i < count; i++) {
            rankedNames[i] = names[i];
            rankedSales[i] = sales[i];
        }

        sortDescending(rankedNames, rankedSales, count);

        System.out.println("--- Ranking & Commission ---");

        double totalCommission = 0;
        for (int i = 0; i < count; i++) {
            double commission = getCommission(rankedSales[i]);
            System.out.printf("%d. %-8s RM%-10.2f %-8s RM%.2f%n",
                    i + 1, rankedNames[i], rankedSales[i], getTier(rankedSales[i]), commission);
            totalCommission = totalCommission + commission;
        }

        System.out.printf("Total commission payout: RM%.2f%n", totalCommission);

        System.out.println("--- Sales Chart (# = RM2000) ---");
        displayBarChart(names, sales, count);

scanner.close();
    }
    public static double getTotal(double[] sales, int count) {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total = total + sales[i];
        }
        return total;
    }
    //This is a method calling another method. getAverage doesn't redo the adding, it asks getTotal to do it.

    public static double getAverage(double[] sales, int count) {
        double total = getTotal(sales, count);
        double average = total / count;
        return average;
    }

    public static int getHighestIndex(double[] sales, int count) {
        int highestIndex = 0;
        for (int i = 1; i < count; i++) {
            if (sales[i] > sales[highestIndex]) {
                highestIndex = i;
            }
        }
        return highestIndex;
    }

    public static int getLowestIndex(double[] sales, int count) {
        int lowestIndex = 0;
        for (int i = 1; i < count; i++) {
            if (sales[i] < sales[lowestIndex]) {
                lowestIndex = i;
            }
        }
        return lowestIndex;
    }

    public static double getCommission(double sales){
        if(sales >= 20000){
            return sales * 0.08;
        }else if(sales >= 10000){
            return sales * 0.05;
        }else if(sales >= 5000){
            return sales * 0.03;
        }else{
            return 0;
        }
    }

    public static String getTier(double sales){
        if(sales >= 20000){
            return "Platinum";
        }else if(sales >= 10000){
            return "Gold";
        }else if(sales >= 5000){
            return "Silver";
        }else{
            return "None";
        }
    }

    public static void sortDescending(String[] names, double[] sales, int count) {
        for (int round = 0; round < count - 1; round++) { //the rounds
            for (int i = 0; i < count - 1 - round; i++) { //one walk through the line
                if (sales[i] < sales[i + 1]) { //right neighbor sold more?
                    // swap the sales
                    double tempSales = sales[i];
                    sales[i] = sales[i + 1];
                    sales[i + 1] = tempSales;

                    // swap the names (so they stay with their sales)
                    String tempName = names[i];
                    names[i] = names[i + 1];
                    names[i + 1] = tempName;
                }
            }
        }
    }

    public static double getMedian(double[] sales, int count) {
        // 1. copy the sales
        double[] sortedSales = new double[count];
        for (int i = 0; i < count; i++) {
            sortedSales[i] = sales[i];
        }

        // 2. sort the copy (sortDescending needs a names array too, so we give it an empty one)
        String[] dummyNames = new String[count];
        sortDescending(dummyNames, sortedSales, count);

        // 3. pick the middle
        if (count % 2 == 1) {
            return sortedSales[count / 2];
        } else {
            return (sortedSales[count / 2 - 1] + sortedSales[count / 2]) / 2;
        }
    }

    public static void displayBarChart(String[] names, double[] sales, int count) {
        for (int i = 0; i < count; i++) {
            int barLength = (int) (sales[i] / 2000);

            System.out.printf("%-8s | ", names[i]);
            for (int j = 0; j < barLength; j++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }

}
