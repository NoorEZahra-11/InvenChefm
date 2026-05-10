package com.example.invenchef.model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ShoppingList {
    private String shoppingListId;
    private LocalDate createdDate;
    private LocalDate targetDate; // Target date for shopping
    private List<ShoppingItem> items;
    private double totalBudget;

    /**
     * Inner class representing a single shopping item.
     */
    public static class ShoppingItem {
        private String itemId;
        private String itemName;
        private double quantity;
        private String unit;
        private double estimatedCost;
        private boolean checked;
        private String category;

        /**
         * Constructor for creating a shopping item.
         *
         * @param itemId         Unique identifier for the item
         * @param itemName       Name of the item
         * @param quantity       Quantity to buy
         * @param unit           Unit of measurement
         * @param estimatedCost  Estimated cost
         * @param category       Category of the item
         */
        public ShoppingItem(String itemId, String itemName, double quantity, String unit,
                            double estimatedCost, String category) {
            this.itemId = itemId;
            this.itemName = itemName;
            this.quantity = quantity;
            this.unit = unit;
            this.estimatedCost = estimatedCost;
            this.category = category;
            this.checked = false;
        }

        // Getters and Setters
        public String getItemId() { return itemId; }
        public void setItemId(String itemId) { this.itemId = itemId; }
        public String getItemName() { return itemName; }
        public void setItemName(String itemName) { this.itemName = itemName; }
        public double getQuantity() { return quantity; }
        public void setQuantity(double quantity) { this.quantity = quantity; }
        public String getUnit() { return unit; }
        public void setUnit(String unit) { this.unit = unit; }
        public double getEstimatedCost() { return estimatedCost; }
        public void setEstimatedCost(double estimatedCost) { this.estimatedCost = estimatedCost; }
        public boolean isChecked() { return checked; }
        public void setChecked(boolean checked) { this.checked = checked; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }

        @Override
        public String toString() {
            return String.format("%s%s %s - $%.2f [%s]",
                    checked ? "✓ " : "  ", quantity, itemName, estimatedCost,
                    checked ? "Done" : "Pending");
        }
    }

    /**
     * Constructor for creating a shopping list.
     *
     * @param shoppingListId Unique identifier for the shopping list
     * @param createdDate    Date when the list was created
     * @param targetDate     Target date for shopping
     * @param totalBudget    Total budget for shopping
     */
    public ShoppingList(String shoppingListId, LocalDate createdDate, LocalDate targetDate,
                        double totalBudget) {
        this.shoppingListId = shoppingListId;
        this.createdDate = createdDate;
        this.targetDate = targetDate;
        this.totalBudget = totalBudget;
        this.items = new ArrayList<>();
    }

    /**
     * Adds an item to the shopping list.
     *
     * @param item The item to add
     */
    public void addItem(ShoppingItem item) {
        items.add(item);
    }

    /**
     * Removes an item from the shopping list by ID.
     *
     * @param itemId The ID of the item to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeItem(String itemId) {
        return items.removeIf(item -> item.getItemId().equals(itemId));
    }

    /**
     * Marks all items as checked/purchased.
     */
    public void markAllAsChecked() {
        items.forEach(item -> item.setChecked(true));
    }

    /**
     * Calculates the total estimated cost of all items.
     *
     * @return Total estimated cost
     */
    public double getTotalCost() {
        return items.stream()
                .mapToDouble(ShoppingItem::getEstimatedCost)
                .sum();
    }

    /**
     * Gets the number of items checked in the shopping list.
     *
     * @return Number of checked items
     */
    public int getCheckedItemsCount() {
        return (int) items.stream()
                .filter(ShoppingItem::isChecked)
                .count();
    }

    /**
     * Gets the shopping progress as a percentage.
     *
     * @return Progress percentage (0-100)
     */
    public double getProgressPercentage() {
        if (items.isEmpty()) return 0;
        return (getCheckedItemsCount() * 100.0) / items.size();
    }

    /**
     * Checks if the total cost exceeds the budget.
     *
     * @return true if over budget, false otherwise
     */
    public boolean isOverBudget() {
        return getTotalCost() > totalBudget;
    }

    // Getters and Setters
    public String getShoppingListId() { return shoppingListId; }
    public void setShoppingListId(String shoppingListId) { this.shoppingListId = shoppingListId; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }
    public List<ShoppingItem> getItems() { return new ArrayList<>(items); }
    public double getTotalBudget() { return totalBudget; }
    public void setTotalBudget(double totalBudget) { this.totalBudget = totalBudget; }
    public int getItemsCount() { return items.size(); }

    /**
     * Gets shopping list summary.
     *
     * @return String containing list details
     */
    public String getShoppingListSummary() {
        return String.format("Shopping List: %d items | Cost: $%.2f / Budget: $%.2f | Progress: %.0f%%",
                items.size(), getTotalCost(), totalBudget, getProgressPercentage());
    }

    @Override
    public String toString() {
        return "ShoppingList{" +
                "shoppingListId='" + shoppingListId + '\'' +
                ", createdDate=" + createdDate +
                ", items=" + items.size() +
                ", totalCost=$" + getTotalCost() +
                '}';
    }

}
