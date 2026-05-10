module com.example.invenchef {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.example.invenchef.ui;

    opens com.example.invenchef.ui to javafx.fxml;
    opens com.example.invenchef.ui.Controller to javafx.fxml;
}