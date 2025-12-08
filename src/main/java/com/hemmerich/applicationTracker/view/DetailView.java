package com.hemmerich.applicationTracker.view;

import com.hemmerich.applicationTracker.model.Application;
import com.hemmerich.applicationTracker.model.Event;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

/**
 * View component to display details and history of a selected Application.
 */
public class DetailView extends VBox {
    private Label titleLabel;
    private ListView<String> historyList;

    public DetailView() {
        this.setPadding(new Insets(10));
        this.setSpacing(10);
        
        titleLabel = new Label("Select an application");
        titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        titleLabel.setWrapText(true);
        titleLabel.setMaxWidth(Double.MAX_VALUE);
        
        historyList = new ListView<>();
        
        this.getChildren().addAll(titleLabel, new Label("History:"), historyList);
    }

    public void showApplication(Application app) {
        if (app == null) {
            titleLabel.setText("No selection");
            historyList.getItems().clear();
            return;
        }
        
        titleLabel.setText(app.getCompanyName() + " - " + app.getJobTitle());
        historyList.getItems().clear();
        for (Event e : app.getHistory()) {
            historyList.getItems().add(e.getEventDate().toString() + ": " + e.getDescription());
        }
    }
}
