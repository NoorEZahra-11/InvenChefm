package com.example.invenchef.ui.Controller;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SplashController {

    // ── FXML LINKS ────────────────────────────────────────────
    @FXML private ProgressBar loadingBar;
    @FXML private Label       loadingLabel;

    // ── INITIALIZE ────────────────────────────────────────────
    // Runs when splash.fxml loads
    // Animates the loading bar then switches to login screen
    @FXML
    public void initialize() {
        startLoadingAnimation();
    }

    // ── LOADING ANIMATION ─────────────────────────────────────
    // Animates progress bar from 0 to 100% over 3 seconds
    // Then automatically switches to login screen
    private void startLoadingAnimation() {

        // Timeline controls what happens at each point in time
        Timeline timeline = new Timeline();

        // At 1 second — progress 33%, update label
        KeyFrame frame1 = new KeyFrame(Duration.seconds(1),
                e -> loadingLabel.setText("Initializing..."),
                new KeyValue(loadingBar.progressProperty(), 0.33)
        );

        // At 2 seconds — progress 66%, update label
        KeyFrame frame2 = new KeyFrame(Duration.seconds(2),
                e -> loadingLabel.setText("Loading data..."),
                new KeyValue(loadingBar.progressProperty(), 0.66)
        );

        // At 3 seconds — progress 100%, then switch to login
        KeyFrame frame3 = new KeyFrame(Duration.seconds(3),
                e -> {
                    loadingLabel.setText("Ready!");
                    loadingBar.setProgress(1.0);
                    switchToLogin();
                },
                new KeyValue(loadingBar.progressProperty(), 1.0)
        );

        timeline.getKeyFrames().addAll(frame1, frame2, frame3);
        timeline.play(); // start the animation
    }

    // ── SWITCH TO LOGIN ───────────────────────────────────────
    // Called after animation finishes — loads login.fxml
    private void switchToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/invenchef/ui/login.fxml"
                    )
            );

            Scene loginScene = new Scene(loader.load(), 950, 550);

            // Get the current window (Stage) and swap the scene
            Stage stage = (Stage) loadingBar.getScene().getWindow();
            stage.setScene(loginScene);
            stage.show();

        } catch (Exception e) {
            System.err.println("Could not load login screen!");
            e.printStackTrace();
        }
    }
}