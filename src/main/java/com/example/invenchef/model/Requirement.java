package com.example.invenchef.model;

public class Requirement {
    private String requirementId;
    private String ingredientName;
    private double quantityNeeded;
    private String unit; // e.g., "kg", "liters", "pieces", "cups", "tablespoons"
    private String notes; // e.g., "chopped", "diced", "minced"

    /**
     * Constructor for creating a requirement.
     *
     * @param requirementId   Unique identifier for the requirement
     * @param ingredientName  Name of the ingredient required
     * @param quantityNeeded  Quantity needed for the recipe
     * @param unit            Unit of measurement
     * @param notes           Preparation notes for the ingredient
     */
    public Requirement(String requirementId, String ingredientName, double quantityNeeded,
                       String unit, String notes) {
        this.requirementId = requirementId;
        this.ingredientName = ingredientName;
        this.quantityNeeded = quantityNeeded;
        this.unit = unit;
        this.notes = notes;
    }

    // Getters and Setters
    public String getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(String requirementId) {
        this.requirementId = requirementId;
    }

    public String getIngredientName() {
        return ingredientName;
    }

    public void setIngredientName(String ingredientName) {
        this.ingredientName = ingredientName;
    }

    public double getQuantityNeeded() {
        return quantityNeeded;
    }

    public void setQuantityNeeded(double quantityNeeded) {
        this.quantityNeeded = quantityNeeded;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Gets formatted requirement information.
     *
     * @return String containing requirement details
     */
    public String getRequirementInfo() {
        return String.format("%s %s %s%s",
                quantityNeeded, unit, ingredientName,
                notes != null && !notes.isEmpty() ? " (" + notes + ")" : "");
    }

    @Override
    public String toString() {
        return "Requirement{" +
                "requirementId='" + requirementId + '\'' +
                ", ingredientName='" + ingredientName + '\'' +
                ", quantityNeeded=" + quantityNeeded +
                ", unit='" + unit + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
