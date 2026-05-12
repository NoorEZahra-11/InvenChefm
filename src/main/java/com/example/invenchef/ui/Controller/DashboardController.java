package com.example.invenchef.ui.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class DashboardController {

    // ================= LABELS =================

    @FXML
    private Label totalIngredientsLabel;

    @FXML
    private Label expiringSoonLabel;

    @FXML
    private Label expiredItemsLabel;

    @FXML
    private Label recipesAvailableLabel;

    @FXML
    private Label inventorySummaryLabel;

    // ================= CONTAINERS =================

    @FXML
    private VBox expiringItemsContainer;

    @FXML
    private VBox recipesContainer;

    // ================= DATA =================

    private int inventoryCount = 0;

    // ================= INITIALIZE =================

    @FXML
    public void initialize() {

        // Example starting values
        totalIngredientsLabel.setText("0");
        expiringSoonLabel.setText("0");
        expiredItemsLabel.setText("0");
        recipesAvailableLabel.setText("0");

        inventorySummaryLabel.setText(
                "Total: 12 items across categories"
        );
    }

    // ================= METHODS =================

    public void increaseInventory() {

        inventoryCount++;

        totalIngredientsLabel.setText(
                String.valueOf(inventoryCount)
        );

        System.out.println(
                "Inventory count: " + inventoryCount
        );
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