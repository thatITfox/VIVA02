package org.group5;

import java.util.Scanner;

public class Q3 {

    static int rows, columns;
    static boolean[][] discovered;
    static char[][] map;
    static int[] islands = new int[26];

    public static int floodFill(char[][] map, int row, int col, char label) {
        int amount = 0;

        if (row < 0 || row >= rows || col < 0 || col >= columns) {
            return 0;
        }

        if (map[row][col] != 'L') {
            return 0;
        }

        if (!discovered[row][col]) {
            discovered[row][col] = true;
            map[row][col] = label;
            amount++;
        }

        amount += floodFill(map, row+1, col, label);
        amount += floodFill(map, row-1, col, label);
        amount += floodFill(map, row, col+1, label);
        amount += floodFill(map, row, col-1, label);

        return amount;
    }

    public static int countIslands(char[][] map, int rows, int columns) {
        int total = 0;

        char label = 'A';
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int count = floodFill(map, row, column, label);
                if (count > 0) {
                    islands[total] = count;
                    label++;
                    total++;
                }
            }
        }

        return total;
    }

    public static void displayMap(char[][] map, int rows, int columns) {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                System.out.print(map[row][column]);
            }
            System.out.println();
        }
    }

    public static int getLargest(int[] sizes, int count) {
        int max = 0, maxindex = 0;
        for (int i = 0; i < count; i++) {
            if (sizes[i] > max) {
                max = sizes[i];
                maxindex = i;
            }
        }

        return maxindex;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter rows and cols: ");
        rows = scanner.nextInt(); columns = scanner.nextInt();

        discovered = new boolean[rows][columns];
        map = new char[rows][columns];

        System.out.println("Enter map:");
        scanner.nextLine();

        for (int row = 0; row < rows; row++) {
            String line = scanner.nextLine();
            for (int column = 0; column < columns; column++) {
                map[row][column] = line.charAt(column);
            }
        }

        int total_islands = countIslands(map, rows, columns);

        if (total_islands == 0) {
            System.out.println("No islands found.");
            scanner.close();
            return;
           
        }

        System.out.println("Labeled map:");
        displayMap(map, rows, columns);

        System.out.println("Number of islands: " + total_islands);
        for (int index = 0; index < total_islands; index++) {
            System.out.println("Island " + (char)('A'+index) + " : " + islands[index] + " cell(s)");
        }

        int largest_island_index = getLargest(islands, total_islands);
        System.out.printf("Largest island: %s (%d cells)", (char)('A' + largest_island_index), islands[largest_island_index]);
scanner.close();
    }
}
