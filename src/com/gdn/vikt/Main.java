package com.gdn.vikt;

import com.gdn.vikt.model.Weight;
import com.gdn.vikt.service.ConnectionService;
import com.gdn.vikt.service.PropertiesService;
import com.gdn.vikt.service.impl.ConnectionServiceImpl;
import com.gdn.vikt.service.impl.PropertiesServiceImpl;
import com.gdn.vikt.util.ImageConstant;
import com.gdn.vikt.util.StringConstant;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.stage.Stage;


public class Main extends Application {

    private ConnectionService connectionService = ConnectionServiceImpl.getInstance();

    @Override
    public void start(Stage primaryStage) throws Exception{
        PropertiesService propertiesService= PropertiesServiceImpl.getInstance();
        propertiesService.setupAppProperties();

        Parent root = FXMLLoader.load(getClass().getResource("/resources/view/main.fxml"));
        primaryStage.getIcons().add(new Image(ImageConstant.URL_ICON));
        primaryStage.setTitle(StringConstant.APP_TITLE);
        primaryStage.setScene(new Scene(root, 500, 400));
        primaryStage.setResizable(false);

        StringProperty weightDataProperty = Weight.weightDataProperty();
        ChangeListener<String> changeListener= new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if(!newValue.equals(oldValue)){
                    Platform.runLater( ()-> setDataToClipboard(newValue));
                }
            }
        };
        weightDataProperty.addListener(changeListener);

        primaryStage.show();
    }

    @Override
    public void stop(){
        try {
            super.stop();
            connectionService.closeConnection();
            Platform.exit();
            System.exit(0);
        }catch (Exception e){

        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    private void setDataToClipboard(String weightString){
        Clipboard clipboard=Clipboard.getSystemClipboard();

        ClipboardContent content=new ClipboardContent();

        content.putString(weightString);

        clipboard.setContent(content);
    }
}
