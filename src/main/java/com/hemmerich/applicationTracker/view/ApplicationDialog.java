package com.hemmerich.applicationTracker.view;

import com.hemmerich.applicationTracker.model.Application;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

/**
 * Dialog for adding or editing an Application.
 */
public class ApplicationDialog extends Dialog<Application> {

    private TextField companyField;
    private TextField jobTitleField;
    private ComboBox<String> statusBox;

    public ApplicationDialog(Application existingApplication) {
        this.setTitle(existingApplication == null ? "Add Application" : "Edit Application");
        this.setHeaderText(existingApplication == null ? "Enter application details" : "Edit application details");

        ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        this.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        companyField = new TextField();
        companyField.setPromptText("Company Name");
        
        jobTitleField = new TextField();
        jobTitleField.setPromptText("Job Title");
        
        statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Applied", "Phone Screen", "Interview Scheduled", "Interview Received", "Rejected", "Offered");
        statusBox.setValue("Applied");

        if (existingApplication != null) {
            companyField.setText(existingApplication.getCompanyName());
            jobTitleField.setText(existingApplication.getJobTitle());
            statusBox.setValue(existingApplication.getStatus());
        }

        grid.add(new Label("Company:"), 0, 0);
        grid.add(companyField, 1, 0);
        grid.add(new Label("Job Title:"), 0, 1);
        grid.add(jobTitleField, 1, 1);
        grid.add(new Label("Status:"), 0, 2);
        grid.add(statusBox, 1, 2);

        this.getDialogPane().setContent(grid);

        // Enable/Disable save button based on input
        javafx.scene.Node saveButton = this.getDialogPane().lookupButton(saveButtonType);
        saveButton.setDisable(existingApplication == null); // Disable initially for new apps

        companyField.textProperty().addListener((observable, oldValue, newValue) -> {
            saveButton.setDisable(newValue.trim().isEmpty());
        });

        this.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                if (existingApplication != null) {
                    existingApplication.setCompanyName(companyField.getText());
                    existingApplication.setJobTitle(jobTitleField.getText());
                    if (!existingApplication.getStatus().equals(statusBox.getValue())) {
                         existingApplication.setStatus(statusBox.getValue());
                    }
                    return existingApplication;
                }
                Application newApp = new Application(companyField.getText(), jobTitleField.getText());
                if (!"Applied".equals(statusBox.getValue())) {
                     newApp.setStatus(statusBox.getValue());
                }
                return newApp;
            }
            return null;
        });
    }
}
