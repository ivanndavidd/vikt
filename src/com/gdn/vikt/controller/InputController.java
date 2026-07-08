package com.gdn.vikt.controller;

import com.gdn.vikt.model.*;
import com.gdn.vikt.service.PropertiesService;
import com.gdn.vikt.service.impl.PropertiesServiceImpl;
import com.gdn.vikt.util.SerialConstant;
import com.gdn.vikt.util.SerialUtil;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * @author Rendi Januar
 */
public class InputController implements Initializable {

    @FXML
    private Button setDefaultButton,saveUpdateButton,refreshPortButton;

    @FXML
    private ChoiceBox<Integer> choiceBitsRate,choiceDataBits;

    @FXML
    private ChoiceBox<Port> choicePort;

    @FXML
    private ChoiceBox<StopBits> choiceStopBits;

    @FXML
    private ChoiceBox<Parity> choiceParity;

    private AppProperties appProperties=AppProperties.getInstance();

    private PropertiesService propertiesService=PropertiesServiceImpl.getInstance();

    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle){
        choicePort.setItems(FXCollections.observableArrayList(SerialUtil.getSerialPort()));
        choiceBitsRate.setItems(FXCollections.observableArrayList(SerialConstant.LIST_BIT_RATE));
        choiceDataBits.setItems(FXCollections.observableArrayList(SerialConstant.LIST_DATA_BITS));
        choiceStopBits.setItems(FXCollections.observableArrayList(SerialConstant.getListStopBits()));
        choiceParity.setItems(FXCollections.observableArrayList(SerialConstant.getListParity()));

        setValueFromAppProperties();
    }

    @FXML
    private void setDefaultAction(ActionEvent event){
        choiceBitsRate.setValue(SerialConstant.DEFAULT_BIT_RATE);
        choiceDataBits.setValue(SerialConstant.DEFAULT_DATA_BITS);
        choiceStopBits.setValue(SerialUtil.getStopBitsById(SerialConstant.DEFAULT_STOP_BITS,choiceStopBits.getItems()));
        choiceParity.setValue(SerialUtil.getParityById(SerialConstant.DEFAULT_PARITY,choiceParity.getItems()));
    }

    @FXML
    private void saveUpdateAction(ActionEvent event) throws Exception {
        appProperties.setPort(choicePort.getValue().getId());
        appProperties.setBitRate(choiceBitsRate.getValue());
        appProperties.setDataBit(choiceDataBits.getValue());
        appProperties.setStopBit(choiceStopBits.getValue().getId());
        appProperties.setParity(choiceParity.getValue().getId());

        propertiesService.updateAppProperties(appProperties);
    }

    @FXML
    private void refreshPortAction(ActionEvent event){
        choicePort.setItems(FXCollections.observableArrayList(SerialUtil.getSerialPort()));
    }

    public void setValueFromAppProperties(){
        choicePort.setValue(SerialUtil.getPortById(appProperties.getPort(),choicePort.getItems()));
        choiceBitsRate.setValue(appProperties.getBitRate());
        choiceDataBits.setValue(appProperties.getDataBit());
        choiceStopBits.setValue(SerialUtil.getStopBitsById(appProperties.getStopBit(),choiceStopBits.getItems()));
        choiceParity.setValue(SerialUtil.getParityById(appProperties.getParity(),choiceParity.getItems()));
    }
}
