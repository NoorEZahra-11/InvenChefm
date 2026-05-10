package com.example.invenchef.model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MealPlan {
    private String mealPlanId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Map<LocalDate, DailyMeals> dailyMealsMap;

    /**
     * Inner class representing meals for a single day.
     */
    public static class DailyMeals {
        private LocalDate date;
        private Recipe breakfast;
        private Recipe lunch;
        private Recipe dinner;
        private List<Recipe> snacks;

        /**
         * Constructor for creating daily meals.
         *
         * @param date The date for these meals
         */
        public DailyMeals(LocalDate date) {
            this.date = date;
            this.snacks = new ArrayList<>();
        }

        // Getters and Setters
        public LocalDate getDate() { return date; }
        public void setDate(LocalDate date) { this.date = date; }
        public Recipe getBreakfast() { return breakfast; }
        public void setBreakfast(Recipe breakfast) { this.breakfast = breakfast; }
        public Recipe getLunch() { return lunch; }
        public void setLunch(Recipe lunch) { this.lunch = lunch; }
        public Recipe getDinner() { return dinner; }
        public void setDinner(Recipe dinner) { this.dinner = dinner; }
        public List<Recipe> getSnacks() { return new ArrayList<>(snacks); }
        public void addSnack(Recipe snack) { snacks.add(snack); }
        public void removeSnack(String recipeId) {
            snacks.removeIf(recipe -> recipe.getRecipeId().equals(recipeId));
        }

        /**
         * Gets all recipes for the day.
         *
         * @return List of all meals for the day
         */
        public List<Recipe> getAllMeals() {
            List<Recipe> allMeals = new ArrayList<>();
            if (breakfast != null) allMeals.add(breakfast);
            if (lunch != null) allMeals.add(lunch);
            if (dinner != null) allMeals.add(dinner);
            allMeals.addAll(snacks);
            return allMeals;
        }

        /**
         * Gets the number of meals planned for the day.
         *
         * @return Total number of meals
         */
        public int getMealCount() {
            int count = 0;
            if (breakfast != null) count++;
            if (lunch != null) count++;
            if (dinner != null) count++;
            count += snacks.size();
            return count;
        }

        /**
         * Gets daily meal summary.
         *
         * @return String containing day's meal plan
         */
        public String getDailySummary() {
            return String.format("%s: Breakfast: %s | Lunch: %s | Dinner: %s | Snacks: %d",
                    date,
                    breakfast != null ? breakfast.getName() : "None",
                    lunch != null ? lunch.getName() : "None",
                    dinner != null ? dinner.getName() : "None",
                    snacks.size());
        }

        @Override
        public String toString() {
            return getDailySummary();
        }
    }

    /**
     * Constructor for creating a meal plan.
     *
     * @param mealPlanId Unique identifier for the meal plan
     * @param startDate  Start date of the meal plan
     * @param endDate    End date of the meal plan
     */
    public MealPlan(String mealPlanId, LocalDate startDate, LocalDate endDate) {
        this.mealPlanId = mealPlanId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.dailyMealsMap = new HashMap<>();
    }

    /**
     * Adds a recipe to a specific meal type for a given date.
     *
     * @param date     The date to add the recipe to
     * @param mealType The meal type ("breakfast", "lunch", "dinner", "snack")
     * @param recipe   The recipe to add
     */
    public void addRecipeToDay(LocalDate date, String mealType, Recipe recipe) {
        DailyMeals dailyMeals = dailyMealsMap.computeIfAbsent(date, DailyMeals::new);

        switch (mealType.toLowerCase()) {
            case "breakfast":
                dailyMeals.setBreakfast(recipe);
                break;
            case "lunch":
                dailyMeals.setLunch(recipe);
                break;
            case "dinner":
                dailyMeals.setDinner(recipe);
                break;
            case "snack":
                dailyMeals.addSnack(recipe);
                break;
            default:
                throw new IllegalArgumentException("Invalid meal type: " + mealType);
        }
    }

    /**
     * Removes a recipe from a specific meal type for a given date.
     *
     * @param date     The date to remove the recipe from
     * @param mealType The meal type ("breakfast", "lunch", "dinner", "snack")
     * @param recipeId The ID of the recipe to remove
     */
    public void removeRecipeFromDay(LocalDate date, String mealType, String recipeId) {
        DailyMeals dailyMeals = dailyMealsMap.get(date);
        if (dailyMeals == null) return;

        switch (mealType.toLowerCase()) {
            case "breakfast":
                if (dailyMeals.getBreakfast() != null &&
                        dailyMeals.getBreakfast().getRecipeId().equals(recipeId)) {
                    dailyMeals.setBreakfast(null);
                }
                break;
            case "lunch":
                if (dailyMeals.getLunch() != null &&
                        dailyMeals.getLunch().getRecipeId().equals(recipeId)) {
                    dailyMeals.setLunch(null);
                }
                break;
            case "dinner":
                if (dailyMeals.getDinner() != null &&
                        dailyMeals.getDinner().getRecipeId().equals(recipeId)) {
                    dailyMeals.setDinner(null);
                }
                break;
            case "snack":
                dailyMeals.removeSnack(recipeId);
                break;
        }
    }

    /**
     * Gets the daily meals for a specific date.
     *
     * @param date The date to retrieve meals for
     * @return DailyMeals object for that date, or null if not found
     */
    public DailyMeals getMealsForDate(LocalDate date) {
        return dailyMealsMap.get(date);
    }

    /**
     * Gets all recipes across the entire meal plan.
     *
     * @return List of all unique recipes in the meal plan
     */
    public List<Recipe> getAllRecipes() {
        List<Recipe> allRecipes = new ArrayList<>();
        for (DailyMeals dailyMeals : dailyMealsMap.values()) {
            allRecipes.addAll(dailyMeals.getAllMeals());
        }
        return allRecipes;
    }

    /**
     * Gets all dates that have meals planned.
     *
     * @return List of dates with meal plans
     */
    public List<LocalDate> getPlannedDates() {
        return new ArrayList<>(dailyMealsMap.keySet());
    }

    /**
     * Gets the total number of meals planned.
     *
     * @return Total number of meals across all days
     */
    public int getTotalMealCount() {
        return dailyMealsMap.values().stream()
                .mapToInt(DailyMeals::getMealCount)
                .sum();
    }

    // Getters and Setters
    public String getMealPlanId() { return mealPlanId; }
    public void setMealPlanId(String mealPlanId) { this.mealPlanId = mealPlanId; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    /**
     * Gets meal plan summary.
     *
     * @return String containing plan details
     */
    public String getMealPlanSummary() {
        return String.format("Meal Plan: %s to %s | %d days planned | %d total meals",
                startDate, endDate, dailyMealsMap.size(), getTotalMealCount());
    }

    @Override
    public String toString() {
        return "MealPlan{" +
                "mealPlanId='" + mealPlanId + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", plannedDays=" + dailyMealsMap.size() +
                '}';
    }
}
