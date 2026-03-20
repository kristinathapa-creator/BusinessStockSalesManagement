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

public class RegisterPage {

    private Stage stage;

    public RegisterPage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.setTitle("Register");

        String bgColor = "#9E7B80";
        String formBg = "#E8D5D3";
        String fieldBg = "#D6CBC9";
        String btnBg = "#C4ABA9";

        // Title
        Label titleLabel = new Label("Register Now!");
        titleLabel.setFont(Font.font("SansSerif", FontWeight.NORMAL, 18));
        titleLabel.setTextFill(Color.web("#2b2b2b"));

        // Form fields
        TextField nameField = new TextField();
        TextField dobField = new TextField();
        TextField addressField = new TextField();
        TextField mobileField = new TextField();
        TextField usernameField = new TextField();
        PasswordField passwordField = new PasswordField();
        PasswordField confirmPasswordField = new PasswordField();

        TextField[] fields = {nameField, dobField, addressField, mobileField, usernameField, passwordField, confirmPasswordField};
        for (TextField f : fields) {
            f.setPrefWidth(180);
            f.setStyle("-fx-background-color: " + fieldBg + "; -fx-border-color: transparent;");
        }

        String[] labelNames = {"Name", "Date of Birth", "Address", "Mobile No.", "Username", "Password", "Confirm Password"};
        TextField[] fieldArr = {nameField, dobField, addressField, mobileField, usernameField, passwordField, confirmPasswordField};

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setPadding(new Insets(20, 20, 10, 20));
        grid.setStyle("-fx-background-color: " + formBg + ";");

        for (int i = 0; i < labelNames.length; i++) {
            Label lbl = new Label(labelNames[i]);
            lbl.setFont(Font.font("SansSerif", 13));
            grid.add(lbl, 0, i);
            grid.add(fieldArr[i], 1, i);
        }

        // Sign Up button
        Button signUpBtn = new Button("Sign Up");
        signUpBtn.setPrefWidth(120);
        signUpBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");

        HBox btnRow = new HBox(signUpBtn);
        btnRow.setAlignment(Pos.CENTER);
        btnRow.setPadding(new Insets(10, 20, 15, 20));
        btnRow.setStyle("-fx-background-color: " + formBg + ";");

        VBox formBox = new VBox(0, grid, btnRow);
        formBox.setStyle("-fx-background-color: " + formBg + "; -fx-border-color: #7A5C60; -fx-border-width: 1;");

        VBox root = new VBox(15);
        root.setPadding(new Insets(25, 25, 25, 25));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: " + bgColor + ";");
        root.getChildren().addAll(titleLabel, formBox);

        // Sign Up action
        signUpBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please fill in all required fields.", ButtonType.OK);
                alert.showAndWait();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Passwords do not match!", ButtonType.OK);
                alert.showAndWait();
                return;
            }

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Registration successful! Please log in.", ButtonType.OK);
            alert.showAndWait();

            // Go back to login
            LoginPage loginPage = new LoginPage(stage);
            loginPage.show();
        });

        Scene scene = new Scene(root, 380, 500);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}