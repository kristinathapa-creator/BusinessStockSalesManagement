package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginPage {

    private Stage stage;

    public LoginPage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.setTitle("Login");

        // Background color
        String bgColor = "#9E7B80";
        String fieldBg = "#D6CBC9";
        String btnBg = "#C4ABA9";

        // Title
        Label titleLabel = new Label("Login");
        titleLabel.setFont(Font.font("SansSerif", FontWeight.NORMAL, 20));
        titleLabel.setTextFill(Color.web("#2b2b2b"));

        // Username
        Label usernameLabel = new Label("Username");
        usernameLabel.setFont(Font.font("SansSerif", 14));
        TextField usernameField = new TextField();
        usernameField.setPrefWidth(200);
        usernameField.setStyle("-fx-background-color: " + fieldBg + "; -fx-border-color: transparent;");

        HBox usernameRow = new HBox(20, usernameLabel, usernameField);
        usernameRow.setAlignment(Pos.CENTER_LEFT);

        // Password
        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("SansSerif", 14));
        PasswordField passwordField = new PasswordField();
        passwordField.setPrefWidth(200);
        passwordField.setStyle("-fx-background-color: " + fieldBg + "; -fx-border-color: transparent;");

        HBox passwordRow = new HBox(20, passwordLabel, passwordField);
        passwordRow.setAlignment(Pos.CENTER_LEFT);

        // Buttons row
        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(120);
        loginBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");

        Button registerBtn = new Button("Register!");
        registerBtn.setPrefWidth(120);
        registerBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");

        HBox buttonsRow = new HBox();
        buttonsRow.setSpacing(0);
        HBox leftBox = new HBox(loginBtn);
        leftBox.setAlignment(Pos.CENTER_LEFT);
        HBox rightBox = new HBox(registerBtn);
        rightBox.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(leftBox, Priority.ALWAYS);
        HBox.setHgrow(rightBox, Priority.ALWAYS);
        buttonsRow.getChildren().addAll(leftBox, rightBox);

        // Forgot password
        Button forgotBtn = new Button("Forgot Password?");
        forgotBtn.setPrefWidth(220);
        forgotBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");
        HBox forgotRow = new HBox(forgotBtn);
        forgotRow.setAlignment(Pos.CENTER);

        // Layout
        VBox root = new VBox(20);
        root.setPadding(new Insets(40, 40, 40, 40));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: " + bgColor + ";");

        root.getChildren().addAll(
                titleLabel,
                new Region() {{ setMinHeight(10); }},
                usernameRow,
                passwordRow,
                new Region() {{ setMinHeight(10); }},
                buttonsRow,
                new Region() {{ setMinHeight(20); }},
                forgotRow
        );

        // Button actions
        loginBtn.setOnAction(e -> {
            // Basic validation - accept any non-empty input
            if (!usernameField.getText().trim().isEmpty() && !passwordField.getText().trim().isEmpty()) {
                DashboardPage dashboard = new DashboardPage(stage);
                dashboard.show();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please enter username and password.", ButtonType.OK);
                alert.showAndWait();
            }
        });

        registerBtn.setOnAction(e -> {
            RegisterPage registerPage = new RegisterPage(stage);
            registerPage.show();
        });

        forgotBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Password reset functionality coming soon.", ButtonType.OK);
            alert.showAndWait();
        });

        Scene scene = new Scene(root, 460, 420);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}