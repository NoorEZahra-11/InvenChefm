package com.example.invenchef.model;
import java.time.LocalDate;

public class PantryStaple extends Ingredient {
    private LocalDate dateAdded;
    private String storageLocation;

    /**
     * Constructor for creating a pantry staple ingredient.
     *
     * @param ingredientId    Unique identifier for the ingredient
     * @param name            Name of the ingredient
     * @param category        Category of the ingredient
     * @param quantity        Quantity available
     * @param unit            Unit of measurement
     * @param dateAdded       Date when the ingredient was added to inventory
     * @param storageLocation Location where the ingredient is stored
     */
    public PantryStaple(String ingredientId, String name, String category, double quantity,
                        String unit, LocalDate dateAdded, String storageLocation) {
        super(ingredientId, name, category, quantity, unit);
        this.dateAdded = dateAdded;
        this.storageLocation = storageLocation;
    }

    /**
     * Pantry staples never expire.
     *
     * @return always false as pantry staples don't expire
     */
    @Override
    public boolean isExpired() {
        return false;
    }

    /**
     * Gets detailed information about the pantry staple.
     *
     * @return String containing pantry staple details
     */
    @Override
    public String getIngredientInfo() {
        return String.format("%s [NON-PERISHABLE] - %s %s - Stored in: %s (Added: %s)",
                getName(), getQuantity(), getUnit(), storageLocation, dateAdded);
    }

    // Getters and Setters
    public LocalDate getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(LocalDate dateAdded) {
        this.dateAdded = dateAdded;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
    }

    @Override
    public String toString() {
        return "PantryStaple{" +
                "name='" + getName() + '\'' +
                ", quantity=" + getQuantity() + getUnit() +
                ", storageLocation='" + storageLocation + '\'' +
                ", dateAdded=" + dateAdded +
                '}';
    }
}
