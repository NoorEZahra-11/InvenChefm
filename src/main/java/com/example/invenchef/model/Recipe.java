package com.example.invenchef.model;
import java.util.ArrayList;
import java.util.List;

public class Recipe {
    private String recipeId;
    private String name;
    private String description;
    private String instructions;
    private int servings;
    private int prepTime; // in minutes
    private int cookTime; // in minutes
    private List<Requirement> requirements;

    /**
     * Constructor for creating a recipe.
     *
     * @param recipeId      Unique identifier for the recipe
     * @param name          Name of the recipe
     * @param description   Brief description of the recipe
     * @param instructions  Cooking instructions
     * @param servings      Number of servings
     * @param prepTime      Preparation time in minutes
     * @param cookTime      Cooking time in minutes
     */
    public Recipe(String recipeId, String name, String description, String instructions,
                  int servings, int prepTime, int cookTime) {
        this.recipeId = recipeId;
        this.name = name;
        this.description = description;
        this.instructions = instructions;
        this.servings = servings;
        this.prepTime = prepTime;
        this.cookTime = cookTime;
        this.requirements = new ArrayList<>();
    }

    /**
     * Adds a requirement (ingredient) to the recipe.
     *
     * @param requirement The requirement to add
     */
    public void addRequirement(Requirement requirement) {
        requirements.add(requirement);
    }

    /**
     * Removes a requirement from the recipe by ID.
     *
     * @param requirementId The ID of the requirement to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeRequirement(String requirementId) {
        return requirements.removeIf(r -> r.getRequirementId().equals(requirementId));
    }

    /**
     * Gets the total time to prepare and cook the recipe.
     *
     * @return Total time in minutes (prep + cook time)
     */
    public int getTotalTime() {
        return prepTime + cookTime;
    }

    /**
     * Gets all requirements for this recipe.
     *
     * @return List of requirements
     */
    public List<Requirement> getRequirements() {
        return new ArrayList<>(requirements);
    }

    /**
     * Gets the number of requirements (ingredients) in this recipe.
     *
     * @return Number of requirements
     */
    public int getRequirementCount() {
        return requirements.size();
    }

    // Getters and Setters
    public String getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(String recipeId) {
        this.recipeId = recipeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public int getServings() {
        return servings;
    }

    public void setServings(int servings) {
        this.servings = servings;
    }

    public int getPrepTime() {
        return prepTime;
    }

    public void setPrepTime(int prepTime) {
        this.prepTime = prepTime;
    }

    public int getCookTime() {
        return cookTime;
    }

    public void setCookTime(int cookTime) {
        this.cookTime = cookTime;
    }

    /**
     * Gets formatted recipe summary.
     *
     * @return String containing recipe details
     */
    public String getRecipeSummary() {
        return String.format("%s (Servings: %d, Time: %d min) - %d ingredients",
                name, servings, getTotalTime(), requirements.size());
    }

    @Override
    public String toString() {
        return "Recipe{" +
                "recipeId='" + recipeId + '\'' +
                ", name='" + name + '\'' +
                ", servings=" + servings +
                ", prepTime=" + prepTime +
                ", cookTime=" + cookTime +
                ", requirements=" + requirements.size() +
                '}';
    }
}
