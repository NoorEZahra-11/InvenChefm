package com.example.invenchef.model;

public abstract class Ingredient {
    private String ingredientId;
    private String name;
    private String category;
    private double quantity;
    private String unit; // e.g., "kg", "liters", "pieces"

    /**
     * Constructor for creating an ingredient.
     *
     * @param ingredientId Unique identifier for the ingredient
     * @param name         Name of the ingredient
     * @param category     Category of the ingredient (e.g., "Vegetable", "Dairy")
     * @param quantity     Quantity available
     * @param unit         Unit of measurement
     */
    public Ingredient(String ingredientId, String name, String category, double quantity, String unit) {
        this.ingredientId = ingredientId;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.unit = unit;
    }

    /**
     * Abstract method to check if the ingredient is expired.
     *
     * @return true if expired, false otherwise
     */
    public abstract boolean isExpired();

    /**
     * Abstract method to get detailed ingredient information.
     *
     * @return String containing ingredient details
     */
    public abstract String getIngredientInfo();

    // Getters and Setters
    public String getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(String ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    @Override
    public String toString() {
        return "Ingredient{" +
                "ingredientId='" + ingredientId + '\'' +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", quantity=" + quantity +
                ", unit='" + unit + '\'' +
                '}';
    }
}
