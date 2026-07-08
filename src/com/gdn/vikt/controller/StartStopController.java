package com.gdn.vikt.controller;

import com.gdn.vikt.model.Notification;
import com.gdn.vikt.service.ConnectionService;
import com.gdn.vikt.service.impl.ConnectionServiceImpl;
import com.gdn.vikt.util.ImageConstant;
import com.gdn.vikt.util.StringConstant;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * @author Rendi Januar
 */
public class StartStopController {
    @FXML
    private ImageView weightImage;

    @FXML
    private Button startButton;

    @FXML
    private MainController mainController;

    private ConnectionService connectionService = ConnectionServiceImpl.getInstance();

    @FXML
    private void startButtonAction(ActionEvent event) throws Exception {
        if(startButton.getText().equals(StringConstant.START)){
            startButton.setText(StringConstant.STOP);
            weightImage.setImage(new Image(ImageConstant.URL_IMAGE_COLOUR));
            this.mainController.disabledRunningTab(true);
            try {
                Notification.appendNotificationData("Open Connection");
                connectionService.openConnection();
            }catch(Exception e){
                Notification.appendNotificationData(e.getMessage());
            }
        }else{
            try {
                connectionService.closeConnection();
                Notification.appendNotificationData("Port already closed");
            }catch(Exception e){
                Notification.appendNotificationData(e.getMessage());
            }
            startButton.setText(StringConstant.START);
            weightImage.setImage(new Image(ImageConstant.URL_IMAGE));
            this.mainController.disabledRunningTab(false);
        }
    }

    public void setParentController(MainController mainController){
        this.mainController=mainController;
    }

    public void closeConnection(){
        try {
            System.out.println("Close Connection in Start Stop Controller");
            connectionService.closeConnection();
        }catch(Exception e){
            Notification.appendNotificationData(e.getMessage());
        }
    }

}
