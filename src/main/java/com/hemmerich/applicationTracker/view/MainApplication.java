package com.hemmerich.applicationTracker.view;
/** MFinal: Job Application Tracker
* @author Jacob Hemmerich
* @version 1.0
* @since 1.0
*/
/*
* OS: Oracle Linux 9.6
* IDE: Visual Studio Code
* Copyright : This is my own original work
* based on specifications issued by our instructor
* Academic Honesty: I attest that this is my original work.
* I have not used unauthorized source code, either modified or
* unmodified, nor used generative AI as a final draft.
* I have not given other fellow student(s) access to my program.
*/
/**
* Driver class to demonstrate the BinaryTree implementation.
* Creates and manipulates two distinct BinaryTree objects as required.
*/

import com.hemmerich.applicationTracker.model.Application;
import com.hemmerich.applicationTracker.controller.ApplicationTracker;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDateTime;

/**
 * Main Entry point for the JavaFX Application.
 * Sets up the primary Stage, Scene, and layout.
 */
public class MainApplication extends javafx.application.Application {

    private TableView<Application> table;
    private ApplicationTracker tracker = new ApplicationTracker();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Job Application Tracker");

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Center: Application Table
        table = new TableView<>();
        
        TableColumn<Application, String> companyCol = new TableColumn<>("Company");
        companyCol.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        
        TableColumn<Application, String> jobCol = new TableColumn<>("Job Title");
        jobCol.setCellValueFactory(new PropertyValueFactory<>("jobTitle"));
        
        TableColumn<Application, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        TableColumn<Application, LocalDateTime> updatedCol = new TableColumn<>("Last Updated");
        updatedCol.setCellValueFactory(new PropertyValueFactory<>("lastUpdated"));
        
        table.getColumns().addAll(companyCol, jobCol, statusCol, updatedCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        root.setCenter(table);

        // Right: Actions & Details
        VBox rightPane = new VBox(10);
        rightPane.setPadding(new Insets(0, 0, 0, 10)); // Left padding
        rightPane.setPrefWidth(300);
        
        DetailView detailView = new DetailView();
        
        Button addButton = new Button("Add Application");
        addButton.setMaxWidth(Double.MAX_VALUE);
        addButton.setOnAction(e -> {
            ApplicationDialog dialog = new ApplicationDialog(null);
            dialog.showAndWait().ifPresent(result -> {
                tracker.addApplication(result);
                table.getItems().setAll(tracker.getSortedApplications());
            });
        });
        
        Button editButton = new Button("Edit Application");
        editButton.setMaxWidth(Double.MAX_VALUE);
        editButton.setOnAction(e -> {
            Application selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                ApplicationDialog dialog = new ApplicationDialog(selected);
                dialog.showAndWait().ifPresent(result -> {
                    // Update happens in-place on the object reference for edits if we re-used the object,
                    // OR if result is a new object with same ID. 
                    // Our Dialog currently updates the EXISTING object if passed.
                    // So just need to refresh view.
                    // But to be safe / consistent with controller pattern:
                    tracker.updateApplication(result); 
                    table.getItems().setAll(tracker.getSortedApplications());
                    detailView.showApplication(result);
                });
            }
        });
        
        Button deleteButton = new Button("Delete Application");
        deleteButton.setMaxWidth(Double.MAX_VALUE);
        deleteButton.setOnAction(e -> {
            Application selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                tracker.deleteApplication(selected.getId());
                table.getItems().setAll(tracker.getSortedApplications());
                detailView.showApplication(null);
            }
        });
        
        Button sortButton = new Button("Sort by Date");
        sortButton.setMaxWidth(Double.MAX_VALUE);
        sortButton.setOnAction(e -> {
            table.getItems().setAll(tracker.getSortedApplications());
        });
        

        
        rightPane.getChildren().addAll(
            new Label("Actions"), 
            addButton, editButton, deleteButton, 
            new Label("Tools"), sortButton,
            new Separator(),
            detailView
        );
        
        root.setRight(rightPane);
        
        // Listener for selection
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            detailView.showApplication(newSelection);
        });

        // Bottom: Simple Status or Details placeholder
        // Can be expanded later or connected to selection
        Label statusLabel = new Label("Ready");
        root.setBottom(statusLabel);

        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
