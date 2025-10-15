package org.uob.a1;

public class Inventory {
    private final int MAX_ITEMS = 10; // Max num. of items allowed
    private String[] items; // Store items in an inventory(list)
    private int count; // Track num. of items in the inventory

    // Constructor class
    public Inventory() {
        this.items = new String[MAX_ITEMS];
        this.count = 0;
    }

    public void addItem(String item) {
        if (count < MAX_ITEMS) { // Check if there's space to add new item
            items[count] = item; // Add item to the next slot in the 10 length array 
            count++;
        } else { // If no space found
            System.out.println("Inventory is full.");
        }
    }

    public int hasItem(String item) {
        for (int i =  0; i < items.length; i++) {
            if (items[i]==item) {
                return i;
            }
        }
        return -1;
    }

    public void removeItem(String item) {
        int pos = hasItem(item); // Stores the index of
        if (pos == -1) { // If item not found
            System.out.println("Item not found in inventory.");
            return;
        }

        for (int i = pos; i < count - 1; i++) { // Shift all items ONE position to the left
            items[i] = items[i + 1];
        }
        items[count - 1] = null;
        count--; 
    }

    public String displayInventory() {
        if (count>0) { // Check if inventory isn't empty
            StringBuilder inv = new StringBuilder(); // Use StringBuilder class to concatenate
            for (int i = 0; i < items.length; i++) {
                if (items[i]!=null) {
                    inv.append(items[i]+" "); // Append to the output string
                }
            }
            return inv.toString(); // Return final string
        } else { // If inventory is empty
            return "Your inventory is empty";
        }
    }
}