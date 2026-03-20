package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class DashboardPage {

    private Stage stage;

    public DashboardPage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.setTitle("Dashboard");

        String bgColor = "#9E7B80";
        String btnBg = "#B8979A";
        String btnHover = "#A8878A";

        // Title
        Label titleLabel = new Label("Dashboard");
        titleLabel.setFont(Font.font("SansSerif", FontWeight.NORMAL, 20));
        titleLabel.setTextFill(Color.web("#2b2b2b"));

        // Menu buttons styled as ovals
        String[] menuItems = {"Manage Products", "Sales", "Profit & Loss", "Logout"};

        VBox menuBox = new VBox(18);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setPadding(new Insets(20, 30, 20, 30));

        for (String item : menuItems) {
            Button btn = createOvalButton(item, btnBg, btnHover);
            btn.setPrefWidth(220);
            btn.setPrefHeight(50);

            btn.setOnAction(e -> handleMenuAction(item));
            menuBox.getChildren().add(btn);
        }

        VBox root = new VBox(20);
        root.setPadding(new Insets(30, 30, 30, 30));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: " + bgColor + ";");
        root.getChildren().addAll(titleLabel, menuBox);

        Scene scene = new Scene(root, 360, 380);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private Button createOvalButton(String text, String color, String hoverColor) {
        Button btn = new Button(text);
        btn.setFont(Font.font("SansSerif", 14));
        String style = "-fx-background-color: " + color + "; " +
                "-fx-background-radius: 50; " +
                "-fx-border-radius: 50; " +
                "-fx-text-fill: #2b2b2b;";
        btn.setStyle(style);

        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: " + hoverColor + "; " +
                "-fx-background-radius: 50; " +
                "-fx-border-radius: 50; " +
                "-fx-text-fill: #2b2b2b;"));
        btn.setOnMouseExited(e -> btn.setStyle(style));

        return btn;
    }

    private void handleMenuAction(String action) {
        switch (action) {
            case "Manage Products":
                ProductPage productPage = new ProductPage(stage);
                productPage.show();
                break;

            case "Sales":
                Salespage salesPage = new Salespage(stage);
                salesPage.show();
                break;

            case "Profit & Loss":
                Profitlosspage profitLossPage = new Profitlosspage(stage);
                profitLossPage.show();
                break;

            case "Logout":
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to logout?", ButtonType.YES, ButtonType.NO);
                confirm.showAndWait().ifPresent(response -> {
                    if (response == ButtonType.YES) {
                        LoginPage loginPage = new LoginPage(stage);
                        loginPage.show();
                    }
                });
                break;
        }
    }
}