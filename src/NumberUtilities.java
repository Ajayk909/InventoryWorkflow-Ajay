/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 91743
 */
public class NumberUtilities {
    public void alertLowStock(String itemName, int stockLevel) {
    if (stockLevel < 5) {
        System.out.println("LOW STOCK ALERT: " + itemName + " remaining: " + stockLevel);
    }
}

    public boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public int findMaximum(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        return max;
    }

    // ✅ New method #1 (for Commit 1)
    public int checkStockLevel(String itemName) {
        // Placeholder logic for lab
        // In a real app, this would check DB or inventory service
        return 10;
    }

    // ✅ New method #2 (for Commit 2)
    public void alertLowStock(String itemName, int stockLevel) {
        if (stockLevel < 5) {
            System.out.println("LOW STOCK ALERT: " + itemName + " remaining: " + stockLevel);
        }
    }
    
}