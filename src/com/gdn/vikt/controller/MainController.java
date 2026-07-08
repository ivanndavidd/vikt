package com.gdn.vikt.controller;

import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private StartStopController startStopController;

    @FXML
    private TabPane tabMenu;

    @FXML
    private Tab tabInput,tabProcess,tabOutput,tabAbout;

    @FXML
    private InputController inputController;

    @FXML
    private OutputController outputController;

    @FXML
    private ProcessController processController;

    @FXML
    private AboutController aboutController;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        startStopController.setParentController(this);
        tabMenu.getSelectionModel().selectedItemProperty().addListener((ObservableValue<? extends Tab> observable,
                                                                        Tab oldValue, Tab newValue) -> {
            if (newValue == tabInput) {
                inputController.setValueFromAppProperties();
            }else if (newValue == tabProcess) {
                processController.setValueFromAppProperties();
            }else if (newValue == tabOutput) {
                outputController.setValueFromAppProperties();
            }else if (newValue == tabAbout){
                aboutController.setScrollToTop();
            }
        });
    }

    public void disabledRunningTab(boolean disabled){
        tabInput.setDisable(disabled);
        tabProcess.setDisable(disabled);
        tabOutput.setDisable(disabled);
    }

}
