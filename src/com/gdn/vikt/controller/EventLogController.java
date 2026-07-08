package com.gdn.vikt.controller;

import com.gdn.vikt.model.Notification;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * @author Rendi Januar
 */
public class EventLogController implements Initializable {

    @FXML
    private TextArea textAreaLog;

    @FXML
    private Button clearLog;

    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle){
        StringProperty notificationDataProperty= Notification.notificationDataProperty();
        textAreaLog.textProperty().bind(notificationDataProperty);
        notificationDataProperty.addListener((observable, oldValue, newValue) -> {
            textAreaLog.end();
        });
    }

    @FXML
    private void clearLogAction(ActionEvent event) throws Exception {
        Notification.clearNotificationData();
    }
}
