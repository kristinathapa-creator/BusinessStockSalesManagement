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

import java.util.ArrayList;
import java.util.List;

public class ProductPage {

    private Stage stage;

    // Simple in-memory product store shared across sessions
    static List<String[]> products = new ArrayList<>();

    public ProductPage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.setTitle("Product");

        String bgColor = "#C4979A";
        String formBg = "#D4A8AA";
        String fieldBg = "#E0C8C8";
        String btnBg = "#D6CBC9";

        // Title bar
        Label titleLabel = new Label("Product");
        titleLabel.setFont(Font.font("SansSerif", FontWeight.NORMAL, 20));
        titleLabel.setTextFill(Color.web("#2b2b2b"));

        Button addBtn = new Button("Add");
        addBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");
        addBtn.setPrefWidth(60);

        HBox titleBar = new HBox();
        titleBar.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        titleBar.getChildren().addAll(titleLabel, spacer, addBtn);
        titleBar.setStyle("-fx-background-color: " + bgColor + ";");
        titleBar.setPadding(new Insets(10, 10, 10, 10));

        // Form fields
        TextField productIdField = new TextField();
        TextField nameField = new TextField();
        TextField costPriceField = new TextField();
        TextField sellingPriceField = new TextField();
        TextField quantityField = new TextField();

        TextField[] fields = {productIdField, nameField, costPriceField, sellingPriceField, quantityField};
        String[] labels = {"Product ID", "Name", "Cost Price", "Selling Price", "Quantity"};

        for (TextField f : fields) {
            f.setPrefWidth(160);
            f.setStyle("-fx-background-color: " + fieldBg + "; -fx-border-color: transparent;");
        }

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setPadding(new Insets(15, 15, 15, 15));
        grid.setStyle("-fx-background-color: " + formBg + ";");

        for (int i = 0; i < labels.length; i++) {
            Label lbl = new Label(labels[i]);
            lbl.setFont(Font.font("SansSerif", 13));
            grid.add(lbl, 0, i);
            grid.add(fields[i], 1, i);
        }

        // Update and View buttons
        Button updateBtn = new Button("Update");
        updateBtn.setPrefWidth(90);
        updateBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");

        Button viewBtn = new Button("View");
        viewBtn.setPrefWidth(90);
        viewBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");

        VBox rightButtons = new VBox(8, updateBtn, viewBtn);
        rightButtons.setAlignment(Pos.CENTER_RIGHT);
        rightButtons.setPadding(new Insets(5, 15, 5, 5));
        rightButtons.setStyle("-fx-background-color: " + formBg + ";");

        HBox formRow = new HBox(0, grid, rightButtons);
        HBox.setHgrow(grid, Priority.ALWAYS);

        // Delete button
        Button deleteBtn = new Button("Delete");
        deleteBtn.setPrefWidth(80);
        deleteBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");

        HBox bottomRow = new HBox(deleteBtn);
        bottomRow.setPadding(new Insets(8, 10, 8, 10));
        bottomRow.setAlignment(Pos.CENTER_LEFT);
        bottomRow.setStyle("-fx-background-color: " + formBg + ";");

        VBox formBox = new VBox(0, formRow, bottomRow);
        formBox.setStyle("-fx-background-color: " + formBg + "; -fx-border-color: #8B6568; -fx-border-width: 1;");
        formBox.setPadding(new Insets(5));

        // Back button
        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #2b2b2b; -fx-border-color: transparent;");
        backBtn.setOnAction(e -> {
            DashboardPage dashboard = new DashboardPage(stage);
            dashboard.show();
        });

        VBox root = new VBox(10);
        root.setStyle("-fx-background-color: " + bgColor + ";");
        root.setPadding(new Insets(10));
        root.getChildren().addAll(titleBar, formBox, backBtn);

        // Button actions
        addBtn.setOnAction(e -> {
            clearFields(fields);
            productIdField.requestFocus();
        });

        updateBtn.setOnAction(e -> {
            String id = productIdField.getText().trim();
            String name = nameField.getText().trim();
            String cost = costPriceField.getText().trim();
            String selling = sellingPriceField.getText().trim();
            String qty = quantityField.getText().trim();

            if (id.isEmpty() || name.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Product ID and Name are required.", ButtonType.OK);
                alert.showAndWait();
                return;
            }

            // Check if product exists, if so update
            boolean found = false;
            for (String[] p : products) {
                if (p[0].equals(id)) {
                    p[1] = name; p[2] = cost; p[3] = selling; p[4] = qty;
                    found = true;
                    break;
                }
            }
            if (!found) {
                products.add(new String[]{id, name, cost, selling, qty});
            }

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Product saved successfully!", ButtonType.OK);
            alert.showAndWait();
        });

        viewBtn.setOnAction(e -> {
            if (products.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "No products found.", ButtonType.OK);
                alert.showAndWait();
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-10s %-15s %-10s %-12s %-8s%n", "ID", "Name", "Cost", "Selling", "Qty"));
            sb.append("-".repeat(60)).append("\n");
            for (String[] p : products) {
                sb.append(String.format("%-10s %-15s %-10s %-12s %-8s%n", p[0], p[1], p[2], p[3], p[4]));
            }

            TextArea ta = new TextArea(sb.toString());
            ta.setEditable(false);
            ta.setFont(Font.font("Monospaced", 12));

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Products");
            alert.setHeaderText("All Products");
            alert.getDialogPane().setContent(ta);
            alert.getDialogPane().setPrefWidth(500);
            alert.showAndWait();
        });

        deleteBtn.setOnAction(e -> {
            String id = productIdField.getText().trim();
            if (id.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Enter the Product ID to delete.", ButtonType.OK);
                alert.showAndWait();
                return;
            }

            boolean removed = products.removeIf(p -> p[0].equals(id));
            if (removed) {
                clearFields(fields);
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Product deleted.", ButtonType.OK);
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Product ID not found.", ButtonType.OK);
                alert.showAndWait();
            }
        });

        Scene scene = new Scene(root, 370, 400);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void clearFields(TextField[] fields) {
        for (TextField f : fields) f.clear();
    }
}