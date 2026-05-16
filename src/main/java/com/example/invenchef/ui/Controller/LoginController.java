package com.example.invenchef.ui.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    // ── FXML LINKS ────────────────────────────────────────────
    @FXML private TextField     emailField;
    @FXML private PasswordField passwordField;
    @FXML private CheckBox      rememberMe;
    @FXML private Label         errorLabel;
    @FXML private Button        loginBtn;
    @FXML private Button        registerBtn;

    // ── INITIALIZE ────────────────────────────────────────────
    @FXML
    public void initialize() {
        // Press Enter on password field to trigger login
        passwordField.setOnAction(event -> handleLogin());

        // Hover effects for login button
        loginBtn.setOnMouseEntered(event ->
                loginBtn.setStyle(
                        "-fx-background-color: #2E7D52; " +
                                "-fx-text-fill: white; " +
                                "-fx-font-size: 14; " +
                                "-fx-font-weight: bold; " +
                                "-fx-background-radius: 8; " +
                                "-fx-cursor: hand; " +
                                "-fx-padding: 12;"
                )
        );
        loginBtn.setOnMouseExited(event ->
                loginBtn.setStyle(
                        "-fx-background-color: #1B5E3B; " +
                                "-fx-text-fill: white; " +
                                "-fx-font-size: 14; " +
                                "-fx-font-weight: bold; " +
                                "-fx-background-radius: 8; " +
                                "-fx-cursor: hand; " +
                                "-fx-padding: 12;"
                )
        );
    }

    // ── HANDLE LOGIN ──────────────────────────────────────────
    @FXML
    private void handleLogin() {
        String email    = emailField.getText().trim();
        String password = passwordField.getText().trim();

        // Validate email
        if (email.isEmpty()) {
            showError("Please enter your email.");
            return;
        }

        if (!email.contains("@")) {
            showError("Please enter a valid email address.");
            return;
        }

        // Validate password
        if (password.isEmpty()) {
            showError("Please enter your password.");
            return;
        }

        if (password.length() < 6) {
            showError("Password must be at least 6 characters.");
            return;
        }

        // Authenticate
        if (authenticate(password)) {
            switchToDashboard();
        } else {
            showError("Incorrect email or password. Please try again.");
            passwordField.clear();
        }
    }

    // ── AUTHENTICATE ──────────────────────────────────────────
    // Replace this with real user database check later
    // For now any password with 6+ characters works
    private boolean authenticate(String password) {
        return password.length() >= 6;
    }

    // ── HANDLE REGISTER ───────────────────────────────────────
    @FXML
    private void handleRegister() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Create Account");
        alert.setHeaderText("Registration");
        alert.setContentText(
                "Registration screen coming soon!\n\n" +
                        "For now use any email and a 6+ character password to sign in."
        );
        alert.showAndWait();
    }

    // ── SWITCH TO DASHBOARD ───────────────────────────────────
    private void switchToDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/invenchef/ui/Dashboard.fxml"
                    )
            );

            Scene dashScene = new Scene(loader.load(), 950, 550);
            Stage stage = (Stage) loginBtn.getScene().getWindow();
            stage.setScene(dashScene);
            stage.setTitle("InvenChef — Dashboard");
            stage.show();

        } catch (Exception e) {
            showError("Could not load dashboard. Please try again.");
        }
    }

    // ── SHOW ERROR ────────────────────────────────────────────
    private void showError(String message) {
        errorLabel.setText("⚠ " + message);
        errorLabel.setVisible(true);
    }
}