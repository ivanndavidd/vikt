package com.gdn.vikt.controller;

import com.gdn.vikt.listener.NumberFieldListener;
import com.gdn.vikt.model.AppProperties;
import com.gdn.vikt.model.RoundMode;
import com.gdn.vikt.service.PropertiesService;
import com.gdn.vikt.service.impl.PropertiesServiceImpl;
import com.gdn.vikt.util.PropertiesConstant;
import com.gdn.vikt.util.SerialConstant;
import com.gdn.vikt.util.SerialUtil;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * @author Rendi Januar
 */
public class ProcessController implements Initializable {

    private AppProperties appProperties=AppProperties.getInstance();

    private PropertiesService propertiesService= PropertiesServiceImpl.getInstance();

    @FXML
    private ChoiceBox<RoundMode> choiceRoundMode;

    @FXML
    private TextField fieldInterval,fieldRepetition,fieldDecimalPlace;

    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle){
        choiceRoundMode.setItems(FXCollections.observableArrayList(SerialConstant.getListRoundMode()));
        fieldInterval.textProperty().addListener(new NumberFieldListener(fieldInterval,
                PropertiesConstant.INTERVAL_MAX_LENGTH));
        fieldRepetition.textProperty().addListener(new NumberFieldListener(fieldRepetition,
                PropertiesConstant.REPETITION_MAX_LENGTH));
        fieldDecimalPlace.textProperty().addListener(new NumberFieldListener(fieldDecimalPlace,
                PropertiesConstant.DECIMAL_PLACE_MAX_LENGTH));
        setValueFromAppProperties();
    }

    @FXML
    private void saveUpdateAction(ActionEvent event) throws Exception {
        appProperties.setInterval(Integer.valueOf(fieldInterval.getText()));
        appProperties.setRepetition(Integer.valueOf(fieldRepetition.getText()));
        appProperties.setDecimalPlace(Integer.valueOf(fieldDecimalPlace.getText()));
        appProperties.setRoundMode(Integer.valueOf(choiceRoundMode.getValue().getId()));
        propertiesService.updateAppProperties(appProperties);
    }

    public void setValueFromAppProperties(){
        choiceRoundMode.setValue(SerialUtil.getRoundModeById(appProperties.getRoundMode(),choiceRoundMode.getItems()));
        fieldInterval.setText(String.valueOf(appProperties.getInterval()));
        fieldRepetition.setText(String.valueOf(appProperties.getRepetition()));
        fieldDecimalPlace.setText(String.valueOf(appProperties.getDecimalPlace()));
    }

}
