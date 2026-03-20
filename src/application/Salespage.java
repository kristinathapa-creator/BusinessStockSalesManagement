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

public class Salespage {

    private Stage stage;
    static List<String[]> sales = new ArrayList<>();

    public Salespage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.setTitle("Sales");

        String bgColor = "#9E7B80";
        String formBg = "#C9A8AC";
        String fieldBg = "#D6CBC9";
        String btnBg = "#B89799";

        Label titleLabel = new Label("Sales");
        titleLabel.setFont(Font.font("SansSerif", FontWeight.NORMAL, 20));
        titleLabel.setTextFill(Color.web("#2b2b2b"));

        // Fields
        TextField productIdField = new TextField();
        TextField quantityField = new TextField();
        TextField priceField = new TextField();
        TextField totalField = new TextField();
        totalField.setEditable(false);

        TextField[] fields = {productIdField, quantityField, priceField, totalField};
        String[] labelNames = {"Product ID", "Quantity Sold", "Selling Price", "Total Amount"};

        for (TextField f : fields) {
            f.setPrefWidth(180);
            f.setStyle("-fx-background-color: " + fieldBg + "; -fx-border-color: transparent;");
        }

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setPadding(new Insets(15));
        grid.setStyle("-fx-background-color: " + formBg + ";");

        for (int i = 0; i < labelNames.length; i++) {
            Label lbl = new Label(labelNames[i]);
            lbl.setFont(Font.font("SansSerif", 13));
            grid.add(lbl, 0, i);
            grid.add(fields[i], 1, i);
        }

        // Calculate total on input
        Runnable calcTotal = () -> {
            try {
                double qty = Double.parseDouble(quantityField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());
                totalField.setText(String.format("%.2f", qty * price));
            } catch (NumberFormatException ex) {
                totalField.clear();
            }
        };
        quantityField.setOnKeyReleased(e -> calcTotal.run());
        priceField.setOnKeyReleased(e -> calcTotal.run());

        Button recordBtn = new Button("Record Sale");
        recordBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");
        recordBtn.setPrefWidth(120);

        Button viewBtn = new Button("View Sales");
        viewBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");
        viewBtn.setPrefWidth(120);

        HBox btns = new HBox(12, recordBtn, viewBtn);
        btns.setAlignment(Pos.CENTER);
        btns.setPadding(new Insets(10, 15, 12, 15));
        btns.setStyle("-fx-background-color: " + formBg + ";");

        VBox formBox = new VBox(0, grid, btns);
        formBox.setStyle("-fx-background-color: " + formBg + "; -fx-border-color: #7A5C60; -fx-border-width: 1;");

        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #2b2b2b;");
        backBtn.setOnAction(e -> { new DashboardPage(stage).show(); });

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: " + bgColor + ";");
        root.getChildren().addAll(titleLabel, formBox, backBtn);

        recordBtn.setOnAction(e -> {
            String id = productIdField.getText().trim();
            String qty = quantityField.getText().trim();
            String price = priceField.getText().trim();
            String total = totalField.getText().trim();

            if (id.isEmpty() || qty.isEmpty() || price.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please fill all fields.", ButtonType.OK).showAndWait();
                return;
            }
            sales.add(new String[]{id, qty, price, total});
            new Alert(Alert.AlertType.INFORMATION, "Sale recorded successfully!", ButtonType.OK).showAndWait();
            for (TextField f : fields) f.clear();
        });

        viewBtn.setOnAction(e -> {
            if (sales.isEmpty()) {
                new Alert(Alert.AlertType.INFORMATION, "No sales recorded yet.", ButtonType.OK).showAndWait();
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-12s %-10s %-12s %-10s%n", "Product ID", "Qty", "Price", "Total"));
            sb.append("-".repeat(50)).append("\n");
            for (String[] s : sales) {
                sb.append(String.format("%-12s %-10s %-12s %-10s%n", s[0], s[1], s[2], s[3]));
            }
            TextArea ta = new TextArea(sb.toString());
            ta.setEditable(false);
            ta.setFont(Font.font("Monospaced", 12));
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Sales Records");
            alert.setHeaderText("All Sales");
            alert.getDialogPane().setContent(ta);
            alert.getDialogPane().setPrefWidth(480);
            alert.showAndWait();
        });

        Scene scene = new Scene(root, 400, 380);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}