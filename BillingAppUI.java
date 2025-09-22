package Billing_App;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BillingAppUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Smart Billing System");

        // Title
        Label title = new Label("Smart Billing Dashboard");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Item name input
        TextField itemNameField = new TextField();
        itemNameField.setPromptText("Item Name");

        // Quantity input
        TextField quantityField = new TextField();
        quantityField.setPromptText("Quantity");

        // Price input
        TextField priceField = new TextField();
        priceField.setPromptText("Price per unit");

        // Add item button
        Button addItemButton = new Button("Add Item");
        addItemButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");

        // Table for billing items
        TableView<String> tableView = new TableView<>();
        tableView.setPlaceholder(new Label("No items added yet."));
        tableView.setPrefHeight(200);
        // (In a real app, you'd define columns for item, quantity, price, total)

        // Total label
        Label totalLabel = new Label("Total: Rs. 0.00");
        totalLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Checkout button
        Button checkoutButton = new Button("Checkout");
        checkoutButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;");

        // Layout for input fields
        HBox inputBox = new HBox(10, itemNameField, quantityField, priceField, addItemButton);
        inputBox.setPadding(new Insets(10));
        inputBox.setStyle("-fx-background-color: #ecf0f1;");

        VBox root = new VBox(20, title, inputBox, tableView, totalLabel, checkoutButton);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f9f9f9;");

        // Set scene and show
        Scene scene = new Scene(root, 800, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
