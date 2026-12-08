package org.group5;

import java.util.Scanner;

public class Q5 {
    static int global_index = 0;
    static String[] item_names = new String[20];
    static int[] item_amounts = new int[20];
    static double[] item_prices = new double[20];

    static int[][][] history = new int[20][50][3];

    // history[i][j] = {type, qty, stock after}; 1=OPENING, 2=SALE, 3=RESTOCK
    static int[] history_counts = new int[20];
    static double total_revenue = 0;

    public static String generateId(int index) {
        String id = "ITM" + String.format("%03d", index);
        return id;
    }

    public static int parseId(String id) {
        if (id == null || !id.matches("ITM\\d{3}")) {
            throw new IllegalArgumentException("Invalid item ID: " + id);
        }
        return Integer.parseInt(id.substring(3));
    }

    public static int findItem(String name) {

        for (int i = 0; i < item_names.length; i++) {
            if (name.equalsIgnoreCase(item_names[i])) {
                return i;
            }
        }

        return -1;
    }

    // returns the array index for an id like ITM002, or -1 if the item does not exist
    public static int findIndexById(String id) {
        int number = parseId(id);
        int index = number - 1;
        if (index < 0 || index >= global_index) {
            return -1;
        }
        return index;
    }

    public static void printReport() {
        if (global_index == 0) {
            System.out.println("No items in inventory.");
            return;
        }

        double totalValue = 0;
        System.out.println("ID Name Stock Value");
        for (int i = 0; i < global_index; i++) {
            double value = item_amounts[i] * item_prices[i];
            totalValue += value;
            System.out.printf(
                    "%s %s %d RM%.2f%s%n",
                    generateId(i + 1), item_names[i], item_amounts[i], value,
                    item_amounts[i] < 5 ? " LOW" : ""
            );
        }
        System.out.printf("Total stock value: RM%.2f%n", totalValue);
    }

    public static void printHistory(String id) {
        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Item not found.");
            return;
        }

        System.out.println("==================================");
        System.out.printf("Item : %s%n", generateId(index + 1));
        System.out.printf("Name : %s%n", item_names[index]);
        System.out.printf("Price : RM%.2f%n", item_prices[index]);
        System.out.printf("Stock : %d%n", item_amounts[index]);
        System.out.println("----------------------------------");

        if (history_counts[index] == 0) {
            System.out.println("No movements.");
        } else {
            System.out.println("No. Type Qty Stock");
            for (int j = 0; j < history_counts[index]; j++) {
                int type = history[index][j][0];
                int qty = history[index][j][1];
                int stock = history[index][j][2];
                String typeName =
                        type == 1 ? "OPENING" : type == 2 ? "SALE" : "RESTOCK";
                System.out.printf("%d %s %+d %d%n", j + 1, typeName, qty, stock);
            }
        }
        System.out.println("==================================");
    }

    public static void addLog(int index, int type, int qty, int stockAfter) {
        if (history_counts[index] < history[index].length) {
            history[index][history_counts[index]][0] = type;
            history[index][history_counts[index]][1] = qty;
            history[index][history_counts[index]][2] = stockAfter;
            history_counts[index]++;
        }
    }

    public static boolean sell(String id, int amount) {
        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Item not found.");
            return false;
        }

        if (amount <= 0 || amount > item_amounts[index]) {
            System.out.println("Insufficient stock.");
            return false;
        }

        item_amounts[index] -= amount;
        int currentstock = item_amounts[index];
        double price = amount * item_prices[index];
        total_revenue += price;

        addLog(index, 2, -amount, currentstock);

        System.out.printf(
                "Sold %d unit(s) of %s for RM%.2f. Stock: %d%n",
                amount, id, price, currentstock
        );
        if (currentstock < 5) {
            System.out.printf("Warning: %s is low on stock.%n", id);
        }
        return true;
    }

    public static boolean restock(String id, int amount) {
        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Item not found.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Invalid quantity.");
            return false;
        }

        item_amounts[index] += amount;
        int currentstock = item_amounts[index];

        addLog(index, 3, amount, currentstock);

        System.out.printf(
                "Restocked %d unit(s) of %s. Stock: %d%n",
                amount, id, currentstock
        );
        return true;
    }

    public static int addItem(String name, int amount, double price) {
        item_names[global_index] = name;
        item_amounts[global_index] = amount;
        item_prices[global_index] = price;
        addLog(global_index, 1, amount, amount);

        global_index++;

        return amount;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("> ");
            String token = scanner.next();

            switch (token) {
                case "ADD" -> {
                    String name = scanner.next();
                    int amount = scanner.nextInt();
                    double price = scanner.nextDouble();

                    if (amount < 0 || price <= 0) {
                        System.out.println("Invalid quantity or price.");
                    } else if (global_index >= item_names.length) {
                        System.out.println("Inventory full.");
                    } else {
                        String generatedId = generateId(global_index + 1);
                        addItem(name, amount, price);

                        System.out.printf(
                                "Item %s added: %s, stock %d @ RM%.2f%n",
                                generatedId, name, amount, price
                        );
                    }
                }
                case "RESTOCK" -> {
                    String id = scanner.next();
                    int amount = scanner.nextInt();

                    restock(id, amount);
                }
                case "SELL" -> {
                    String id = scanner.next();
                    int amount = scanner.nextInt();

                    sell(id, amount);
                }
                case "HISTORY" -> {
                    String id = scanner.next();

                    printHistory(id);
                }
                case "REPORT" -> {
                    printReport();
                }
                case "EXIT" -> {
                    System.out.printf("Total revenue: RM%.2f%n", total_revenue);
                    System.out.println("Goodbye.");
scanner.close();
                    return;
                }
                default -> {
                    System.out.println("Invalid command.");
                }
            }
        }

   }
}