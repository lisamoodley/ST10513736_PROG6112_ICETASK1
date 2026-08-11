package com.mycompany.icetask1;

import java.util.Scanner;

public class ICETASK1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] arrSales = new int[7][3];
        String[] arrDays = {"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"};
        String[] arrBouquets = {"ROSES", "TULIPS", "LILIES"};

        for (int row = 0; row < arrSales.length; row++) {
            System.out.println("Enter sales for " + arrDays[row] + ":");
            for (int col = 0; col < arrSales[row].length; col++) {
                System.out.println(arrBouquets[col] + ":");
                arrSales[row][col] = input.nextInt();
            }
        }

        System.out.println("\nFLOWER SHOP WEEKLY SALES REPORT");
        System.out.println("===================================");
        System.out.printf("%-12s%10s%10s%10s%10s%n", "DAY", "ROSES", "TULIPS", "LILIES", "TOTAL");
        System.out.println("-----------------------------------");

        int[] bouquetTotals = new int[arrBouquets.length];
        int overallTotal = 0;

        for (int row = 0; row < arrSales.length; row++) {
            int dailyTotal = 0;
            for (int col = 0; col < arrSales[row].length; col++) {
                bouquetTotals[col] += arrSales[row][col];
                dailyTotal += arrSales[row][col];
            }
            overallTotal += dailyTotal;

            System.out.printf("%-12s%10d%10d%10d%10d%n", arrDays[row], arrSales[row][0], arrSales[row][1], arrSales[row][2], dailyTotal);

        }
        System.out.println("-----------------------------------");
        System.out.printf("%-12s%10d%10d%10d%10d%n", "TOTAL", bouquetTotals[0], bouquetTotals[1], bouquetTotals[2], overallTotal);
        System.out.println("Total sales for Roses: " + bouquetTotals[0]);
        System.out.println("Total sales for Tulips: " + bouquetTotals[1]);
        System.out.println("Total sales for Lilies: " + bouquetTotals[2]);
        System.out.println("Overall total sales for the week: R " + overallTotal);
        input.close();
    }

}
