package app;

import java.util.HashMap;

public class InventoryMgmt {

    private HashMap<String, Integer> inventory = new HashMap<>();

    public synchronized void addStock(String productId, int quantity) {
        int currentQty = inventory.getOrDefault(productId, 0);
        int newQty = currentQty + quantity;
        inventory.put(productId, newQty);

        System.out.println(Thread.currentThread().getName() +
                " added " + quantity + " to " + productId +
                " | New stock = " + newQty);
    }

    public synchronized void removeStock(String productId, int quantity) {
        int currentQty = inventory.getOrDefault(productId, 0);

        if (currentQty < quantity) {
            System.out.println(Thread.currentThread().getName() +
                    " tried to remove " + quantity + " but only " +
                    currentQty + " available.");
        } else {
            int newQty = currentQty - quantity;
            inventory.put(productId, newQty);

            System.out.println(Thread.currentThread().getName() +
                    " removed " + quantity + " from " + productId +
                    " | New stock = " + newQty);
        }
    }
}
