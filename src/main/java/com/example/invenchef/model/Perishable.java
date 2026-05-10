package com.example.invenchef.model;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class Perishable extends Ingredient {
    private LocalDate expiryDate;
    private LocalDate dateAdded;

    /**
     * Constructor for creating a perishable ingredient.
     *
     * @param ingredientId Unique identifier for the ingredient
     * @param name         Name of the ingredient
     * @param category     Category of the ingredient
     * @param quantity     Quantity available
     * @param unit         Unit of measurement
     * @param expiryDate   Date when the ingredient expires
     * @param dateAdded    Date when the ingredient was added to inventory
     */
    public Perishable(String ingredientId, String name, String category, double quantity,
                      String unit, LocalDate expiryDate, LocalDate dateAdded) {
        super(ingredientId, name, category, quantity, unit);
        this.expiryDate = expiryDate;
        this.dateAdded = dateAdded;
    }

    /**
     * Checks if the ingredient has expired.
     *
     * @return true if the current date is past the expiry date, false otherwise
     */
    @Override
    public boolean isExpired() {
        return LocalDate.now().isAfter(expiryDate);
    }

    /**
     * Gets the number of days until the ingredient expires.
     *
     * @return Number of days until expiry (negative if already expired)
     */
    public long getDaysUntilExpiry() {
        return ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }

    /**
     * Gets detailed information about the perishable ingredient.
     *
     * @return String containing expiry status and details
     */
    @Override
    public String getIngredientInfo() {
        String status = isExpired() ? "EXPIRED" : "FRESH";
        return String.format("%s [%s] - %s %s - Expires: %s (%d days)",
                getName(), status, getQuantity(), getUnit(), expiryDate, getDaysUntilExpiry());
    }

    // Getters and Setters
    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public LocalDate getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(LocalDate dateAdded) {
        this.dateAdded = dateAdded;
    }

    @Override
    public String toString() {
        return "Perishable{" +
                "name='" + getName() + '\'' +
                ", quantity=" + getQuantity() + getUnit() +
                ", expiryDate=" + expiryDate +
                ", dateAdded=" + dateAdded +
                ", expired=" + isExpired() +
                '}';
    }
}
