package com.example.invenchef.ui;
import javafx.application.Application;   // defines start(Stage) — entry point of app
import javafx.geometry.Insets;           // padding/spacing around elements
import javafx.geometry.Pos;              // alignment control (CENTER, LEFT, etc.)
import javafx.scene.Scene;// wraps all UI and goes inside Stage
import javafx.scene.control.Label;      // displays text on screen
import javafx.scene.layout.*;           // VBox, HBox, BorderPane, Region, Priority
import javafx.scene.paint.Color;        // colors for text, shapes, backgrounds
import javafx.scene.text.Font;          // font family and size
import javafx.scene.text.FontWeight;    // font thickness (BOLD, NORMAL)
import javafx.stage.Stage;             // the actual window of your app

public class Dashboard extends Application {

    // ── COLORS ────────────────────────────────────────────────
    String DARK_GREEN = "#1B5E3B";   // top bar and active sidebar
    String MED_GREEN  = "#2E7D52";   // sidebar background

    // ── START (runs when the app opens) ───────────────────────
    @Override
    public void start(Stage stage) {

        // ══════════════════════════════════════════════════════
        // 1. TOP BAR
        // ══════════════════════════════════════════════════════
        HBox topBar = new HBox();
        topBar.setStyle("-fx-background-color: " + DARK_GREEN + ";");
        topBar.setPadding(new Insets(14, 28, 12, 20));
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label dashTitle = new Label("Dashboard");
        dashTitle.setFont(new Font("Arial", 18));
        dashTitle.setTextFill(Color.WHITE);

        Label appName = new Label("InvenChef");
        appName.setFont(new Font("Arial", 18));
        appName.setTextFill(Color.WHITE);

        // Spacer pushes AppName to the right corner
        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);

        topBar.getChildren().addAll(dashTitle, topSpacer, appName);

        // ══════════════════════════════════════════════════════
        // 2. SIDEBAR (left menu)
        // ══════════════════════════════════════════════════════
        VBox sidebar = new VBox(5);
        sidebar.setStyle("-fx-background-color: " + MED_GREEN + ";");
        sidebar.setPadding(new Insets(10, 0, 0, 0));
        sidebar.setPrefWidth(140);

        // Menu items — emoji + text
        String[] menuItems = {
                "🏡 Dashboard",
                "📦 Inventory",
                "🍽 Recipes",
                "🛒 Shopping",
                "📅 Planner"
        };

        VBox navMenu = new VBox();

        // Loop: create one clickable row for each menu item
        for (String item : menuItems) {
            Label label = new Label(item);
            label.setTextFill(Color.WHITE);
            label.setFont(new Font("Arial", 13));

            HBox row = new HBox(10, label);
            row.setPadding(new Insets(13, 20, 13, 18));
            row.setAlignment(Pos.CENTER_LEFT);

            // Hover effect: green highlight when mouse enters
            row.setOnMouseEntered(e ->
                    row.setStyle("-fx-background-color: #3a9e68; -fx-cursor: hand;")
            );
            // Remove highlight when mouse leaves
            row.setOnMouseExited(e ->
                    row.setStyle("-fx-background-color: transparent; -fx-cursor: hand;")
            );

            navMenu.getChildren().add(row);
        }

        // Spacer pushes Settings to the very bottom of sidebar
        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);

        // Settings row at the bottom
        Label settingsIcon = new Label("⚙");
        settingsIcon.setTextFill(Color.WHITE);

        Label settingsText = new Label("Settings");
        settingsText.setTextFill(Color.WHITE);

        HBox settingsRow = new HBox(10, settingsIcon, settingsText);
        settingsRow.setPadding(new Insets(13, 20, 13, 18));
        settingsRow.setAlignment(Pos.CENTER_LEFT);
        settingsRow.setOnMouseEntered(e ->
                settingsRow.setStyle("-fx-background-color: #3a9e68; -fx-cursor: hand;")
        );
        settingsRow.setOnMouseExited(e ->
                settingsRow.setStyle("-fx-background-color: transparent; -fx-cursor: hand;")
        );

        // navMenu on top → spacer fills gap → settings at bottom
        sidebar.getChildren().addAll(navMenu, sideSpacer, settingsRow);

        // ══════════════════════════════════════════════════════
        // 3. STAT CARDS ROW (4 summary cards at the top)
        // ══════════════════════════════════════════════════════
        HBox statsRow = new HBox(15);
        statsRow.setPadding(new Insets(20, 20, 10, 20));

        VBox card1 = makeStatCard("●", "0", "Total Ingredients", "In Inventory",           "#4CAF50");
        VBox card2 = makeStatCard("●", "0", "Expiring Soon",     "Use them soon",           "#FF9800");
        VBox card3 = makeStatCard("●", "0", "Expired Items",     "Remove from fridge",      "#F44336");
        VBox card4 = makeStatCard("●", "0", "Recipes Available", "Cook with what you have", "#2196F3");

        // Each card grows equally to fill the row
        HBox.setHgrow(card1, Priority.ALWAYS);
        HBox.setHgrow(card2, Priority.ALWAYS);
        HBox.setHgrow(card3, Priority.ALWAYS);
        HBox.setHgrow(card4, Priority.ALWAYS);

        statsRow.getChildren().addAll(card1, card2, card3, card4);

        // ══════════════════════════════════════════════════════
        // 4. EXPIRING SOON PANEL
        // ══════════════════════════════════════════════════════
        VBox expiringPanel = new VBox(8);
        expiringPanel.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        expiringPanel.setPadding(new Insets(15));

        Label expiringTitle = new Label("Expiring Soon");
        expiringTitle.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        // FIX: actually call makeExpiringRow() to show real rows
        HBox row1 = makeExpiringRow("Milk",     "2 days");
        HBox row2 = makeExpiringRow("Eggs",     "4 days");
        HBox row3 = makeExpiringRow("Yoghurt",  "6 days");

        expiringPanel.getChildren().addAll(expiringTitle, row1, row2, row3);

        // ══════════════════════════════════════════════════════
        // 5. SUGGESTED RECIPES PANEL
        // ══════════════════════════════════════════════════════
        VBox recipesPanel = new VBox(8);
        recipesPanel.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        recipesPanel.setPadding(new Insets(15));

        Label recipesTitle = new Label("Suggested Recipes");
        recipesTitle.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        // FIX: actually call makeRecipeCard() to show real cards
        VBox recipe1 = makeRecipeCard("Pasta Carbonara", "90% match", "20 mins");
        VBox recipe2 = makeRecipeCard("Omelette",        "85% match", "10 mins");

        recipesPanel.getChildren().addAll(recipesTitle, recipe1, recipe2);

        // ══════════════════════════════════════════════════════
        // 6. INVENTORY OVERVIEW PANEL
        // ══════════════════════════════════════════════════════
        VBox inventoryPanel = new VBox(8);
        inventoryPanel.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        inventoryPanel.setPadding(new Insets(15));

        Label inventoryTitle = new Label("Inventory Overview");
        inventoryTitle.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        // FIX: use makeLegendItem() to show category breakdown
        // Pass the text label directly (no emoji removal needed now)
        HBox legend1 = makeLegendItem("Perishable",   "#4CAF50");
        HBox legend2 = makeLegendItem("Pantry Staple","#2196F3");
        HBox legend3 = makeLegendItem("Expired",      "#F44336");

        // Summary counts
        Label countInfo = new Label("Total: 0 items across 2 categories");
        countInfo.setFont(Font.font("Arial", 12));
        countInfo.setTextFill(Color.GRAY);

        inventoryPanel.getChildren().addAll(
                inventoryTitle, legend1, legend2, legend3, countInfo
        );

        // ══════════════════════════════════════════════════════
        // 7. BOTTOM ROW (3 panels side by side)
        // ══════════════════════════════════════════════════════
        HBox bottomRow = new HBox(15);
        bottomRow.setPadding(new Insets(0, 20, 20, 20));

        // Each panel grows to fill equal width
        HBox.setHgrow(expiringPanel,  Priority.ALWAYS);
        HBox.setHgrow(recipesPanel,   Priority.ALWAYS);
        HBox.setHgrow(inventoryPanel, Priority.ALWAYS);

        // Each panel grows to fill equal height
        VBox.setVgrow(expiringPanel,  Priority.ALWAYS);
        VBox.setVgrow(recipesPanel,   Priority.ALWAYS);
        VBox.setVgrow(inventoryPanel, Priority.ALWAYS);

        bottomRow.getChildren().addAll(expiringPanel, recipesPanel, inventoryPanel);

        // ══════════════════════════════════════════════════════
        // 8. CENTER (stats on top + bottom row below)
        // ══════════════════════════════════════════════════════
        VBox center = new VBox(15);
        center.setStyle("-fx-background-color: #F5F5F5;");
        VBox.setVgrow(bottomRow, Priority.ALWAYS); // bottomRow fills remaining space
        center.getChildren().addAll(statsRow, bottomRow);

        // ══════════════════════════════════════════════════════
        // 9. ROOT LAYOUT (BorderPane slots: top, left, center)
        // ══════════════════════════════════════════════════════
        BorderPane root = new BorderPane();
        root.setTop(topBar);    // top bar goes in the TOP slot
        root.setLeft(sidebar);  // sidebar goes in the LEFT slot
        root.setCenter(center); // main content goes in the CENTER slot

        // ══════════════════════════════════════════════════════
        // 10. SCENE AND STAGE (wrap everything and show window)
        // ══════════════════════════════════════════════════════
        Scene scene = new Scene(root, 950, 550);
        stage.setTitle("InvenChef");
        stage.setScene(scene);
        stage.show(); // opens the window
    }

    // ══════════════════════════════════════════════════════════
    // HELPER METHOD 1: Make a Stat Card
    // Used for the 4 summary boxes at the top
    // ══════════════════════════════════════════════════════════
    private VBox makeStatCard(String dot, String number, String title, String subtitle, String color) {
        VBox card = new VBox(5);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        card.setPadding(new Insets(15));

        // Top row: colored dot + big number
        HBox topRow = new HBox(10);
        topRow.setAlignment(Pos.CENTER_LEFT);

        Label dotLabel = new Label(dot);
        dotLabel.setFont(Font.font(20));
        dotLabel.setTextFill(Color.web(color)); // color the dot

        Label numLabel = new Label(number);
        numLabel.setFont(Font.font("Arial", FontWeight.BOLD, 26));

        topRow.getChildren().addAll(dotLabel, numLabel);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        Label subLabel = new Label(subtitle);
        subLabel.setFont(Font.font("Arial", 11));
        subLabel.setTextFill(Color.GRAY);

        card.getChildren().addAll(topRow, titleLabel, subLabel);
        return card;
    }

    // ══════════════════════════════════════════════════════════
    // HELPER METHOD 2: Make an Expiring Row
    // Shows one ingredient + a colored badge showing days left
    // ══════════════════════════════════════════════════════════
    private HBox makeExpiringRow(String itemName, String days) {
        HBox row = new HBox();
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(8, 10, 8, 10));
        row.setStyle("-fx-background-color: #F9F9F9; -fx-background-radius: 6;");

        Label name = new Label(itemName);
        name.setFont(Font.font("Arial", 13));

        // Spacer pushes badge to the right side
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Orange badge showing days remaining
        Label badge = new Label(days);
        badge.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        badge.setTextFill(Color.WHITE);
        badge.setPadding(new Insets(4, 10, 4, 10));
        badge.setStyle("-fx-background-color: #FF9800; -fx-background-radius: 5;");

        row.getChildren().addAll(name, spacer, badge);
        return row;
    }

    // ══════════════════════════════════════════════════════════
    // HELPER METHOD 3: Make a Recipe Card
    // Shows recipe icon, name, match %, and cook time
    // ══════════════════════════════════════════════════════════
    private VBox makeRecipeCard(String name, String match, String time) {
        HBox card = new HBox(10);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(10));
        card.setStyle("-fx-background-color: #E8F5E9; -fx-background-radius: 8;");

        Label icon = new Label("🍽");
        icon.setFont(Font.font(22));

        VBox info = new VBox(3);

        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        // Match % badge + time label side by side
        HBox meta = new HBox(10);

        Label matchLabel = new Label(match);
        matchLabel.setTextFill(Color.WHITE);
        matchLabel.setPadding(new Insets(2, 8, 2, 8));
        matchLabel.setStyle("-fx-background-color: #4CAF50; -fx-background-radius: 4;");
        matchLabel.setFont(Font.font("Arial", 11));

        Label timeLabel = new Label("⏱ " + time);
        timeLabel.setFont(Font.font("Arial", 11));
        timeLabel.setTextFill(Color.GRAY);

        meta.getChildren().addAll(matchLabel, timeLabel);
        info.getChildren().addAll(nameLabel, meta);
        card.getChildren().addAll(icon, info);

        // Wrap in VBox so it stacks vertically in the panel
        return new VBox(card);
    }

    // ══════════════════════════════════════════════════════════
    // HELPER METHOD 4: Make a Legend Item
    // FIX: takes plain text label — no emoji removal needed
    // Shows a colored dot + category name
    // ══════════════════════════════════════════════════════════
    private HBox makeLegendItem(String label, String color) {
        HBox item = new HBox(10);
        item.setAlignment(Pos.CENTER_LEFT);

        // Colored dot
        Label dot = new Label("●");
        dot.setTextFill(Color.web(color));
        dot.setFont(Font.font(16));

        // Plain text label — FIX: no substring() needed
        Label text = new Label(label);
        text.setFont(Font.font("Arial", 13));

        item.getChildren().addAll(dot, text);
        return item;
    }

    // ── MAIN (launches the app) ───────────────────────────────
    public static void main(String[] args) {
        launch(args);
    }
}
