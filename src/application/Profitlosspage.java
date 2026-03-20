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

public class Profitlosspage {

    private Stage stage;

    public Profitlosspage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        stage.setTitle("Profit & Loss");

        String bgColor = "#9E7B80";
        String cardBg = "#C9A8AC";
        String fieldBg = "#D6CBC9";
        String btnBg = "#B89799";

        Label titleLabel = new Label("Profit & Loss");
        titleLabel.setFont(Font.font("SansSerif", FontWeight.NORMAL, 20));
        titleLabel.setTextFill(Color.web("#2b2b2b"));

        // Summary calculated from products and sales
        double totalRevenue = 0;
        double totalCost = 0;

        for (String[] sale : Salespage.sales) {
            try {
                double qty = Double.parseDouble(sale[1]);
                double sellingPrice = Double.parseDouble(sale[2]);
                totalRevenue += qty * sellingPrice;

                // Match with product cost
                String pid = sale[0];
                for (String[] product : ProductPage.products) {
                    if (product[0].equals(pid)) {
                        double costPrice = Double.parseDouble(product[2].isEmpty() ? "0" : product[2]);
                        totalCost += qty * costPrice;
                        break;
                    }
                }
            } catch (NumberFormatException ignored) {}
        }

        double profit = totalRevenue - totalCost;

        // Display cards
        VBox summaryBox = new VBox(12);
        summaryBox.setPadding(new Insets(15));
        summaryBox.setStyle("-fx-background-color: " + cardBg + "; -fx-border-color: #7A5C60; -fx-border-width: 1;");

        summaryBox.getChildren().addAll(
                makeRow("Total Revenue:", String.format("Rs. %.2f", totalRevenue), fieldBg),
                makeRow("Total Cost:", String.format("Rs. %.2f", totalCost), fieldBg),
                makeDivider(),
                makeRow(profit >= 0 ? "Net Profit:" : "Net Loss:", String.format("Rs. %.2f", Math.abs(profit)), fieldBg)
        );

        // Color profit/loss indicator
        Label statusLabel = new Label(profit >= 0 ? "▲ In Profit" : "▼ In Loss");
        statusLabel.setFont(Font.font("SansSerif", FontWeight.BOLD, 14));
        statusLabel.setTextFill(profit >= 0 ? Color.web("#2E7D32") : Color.web("#C62828"));

        Button refreshBtn = new Button("Refresh");
        refreshBtn.setStyle("-fx-background-color: " + btnBg + "; -fx-border-radius: 4; -fx-background-radius: 4;");
        refreshBtn.setOnAction(e -> { new Profitlosspage(stage).show(); });

        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #2b2b2b;");
        backBtn.setOnAction(e -> { new DashboardPage(stage).show(); });

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: " + bgColor + ";");
        root.getChildren().addAll(titleLabel, summaryBox, statusLabel, refreshBtn, backBtn);

        Scene scene = new Scene(root, 380, 360);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private HBox makeRow(String label, String value, String fieldBg) {
        Label lbl = new Label(label);
        lbl.setFont(Font.font("SansSerif", FontWeight.NORMAL, 13));
        lbl.setMinWidth(130);

        Label val = new Label(value);
        val.setFont(Font.font("SansSerif", FontWeight.BOLD, 13));
        val.setStyle("-fx-background-color: " + fieldBg + "; -fx-padding: 4 10 4 10;");
        val.setMinWidth(140);

        HBox row = new HBox(15, lbl, val);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private Region makeDivider() {
        Region div = new Region();
        div.setMinHeight(1);
        div.setStyle("-fx-background-color: #8B6568;");
        return div;
    }
}