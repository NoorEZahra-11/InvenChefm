package com.example.invenchef.ui;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Dashboard extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Load splash screen first
        // SplashController will auto switch to login after 3 seconds
        FXMLLoader fxmlLoader = new FXMLLoader(
                Dashboard.class.getResource("/com/example/invenchef/ui/Splash.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        stage.setScene(scene);
        stage.setTitle("InvenChef");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}