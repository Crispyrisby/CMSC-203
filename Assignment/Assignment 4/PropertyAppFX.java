/*
Class: CMSC203 CRN 40539 
Program: Assignment 4
Instructor: Dr. Grinberg 
Summary of Description: this is a code that takes Property Management application in Java that manages multiple properties owned or managed by a company
Due Date: 07/13/2026 
Integrity Pledge: I pledge that I have completed the programming assignment independently. 
I have not copied the code from a student or any source. 
Student Name: Alex Nizeyimana 
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {

    private final ManagementCompany company = new ManagementCompany("Campus Realty ", " 123-45-6789");

    @Override
    public void start(Stage stage) {
        TextField propertyNameField = new TextField();
        TextField cityField = new TextField();
        TextField rentField = new TextField();
        TextField ownerField = new TextField();

        Button addButton = new Button("Add Property");
        Button showAllButton = new Button("Show All Properties");
        Button showTotalButton = new Button("Show Total Rent");

        TextArea output = new TextArea();
        output.setEditable(false);
        output.setPrefRowCount(12);

        addButton.setOnAction(e -> {
            String propertyName = propertyNameField.getText().trim();
            String city = cityField.getText().trim();
            String owner = ownerField.getText().trim();

            double rentAmount;
            try {
                rentAmount = Double.parseDouble(rentField.getText().trim());
            } catch (Exception ex) {
                output.setText("Invalid rent amount. Enter a number (e.g., 2500 or 2500.50).");
                return;
            }

            int index = company.addProperty(new Property(propertyName, city, rentAmount, owner));
            if (index == -1) {
                output.setText("Cannot add property: company array is full (max = " + ManagementCompany.MAX_PROPERTIES + ").");
                return;
            }
            if (index == -2) {
                output.setText("Cannot add property: null property input.");
                return;
            }

            output.setText("Property added at index " + index + ".\n");
        });

        showAllButton.setOnAction(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append(company.toString()).append("\n");
            sb.append("Total Rent: $").append(company.totalRent());
            output.setText(sb.toString());
        });

        showTotalButton.setOnAction(e -> {
            output.setText("Total Rent: " + company.totalRent());
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(8);
        grid.setVgap(10);

        grid.add(new Label("Property Name:"), 0, 0);
        grid.add(propertyNameField, 1, 0);

        grid.add(new Label("City:"), 0, 1);
        grid.add(cityField, 1, 1);

        grid.add(new Label("Rent:"), 0, 2);
        grid.add(rentField, 1, 2);

        grid.add(new Label("Owner:"), 0, 3);
        grid.add(ownerField, 1, 3);

        HBox buttons = new HBox(10, addButton, showAllButton, showTotalButton);

        VBox root = new VBox(10, grid, buttons, output);
        root.setPadding(new Insets(10));

        stage.setTitle("Property Management");
        stage.setScene(new Scene(root, 520, 380));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
