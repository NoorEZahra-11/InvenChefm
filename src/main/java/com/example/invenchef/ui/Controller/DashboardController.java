package com.example.invenchef.ui.Controller;

public class DashboardController {
    private int inventoryCount = 0;

    public void increaseInventory() {
        inventoryCount++;
        System.out.println("Inventory count: " + inventoryCount);
    }

    public void openRecipes() {
        System.out.println("Opening recipes...");
    }

    public void openShopping() {
        System.out.println("Opening shopping...");
    }

    public void openPlanner() {
        System.out.println("Opening planner...");
    }

}
