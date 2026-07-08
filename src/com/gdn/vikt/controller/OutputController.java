package com.gdn.vikt.controller;

import com.gdn.vikt.listener.TemplateFieldListener;
import com.gdn.vikt.model.AppProperties;
import com.gdn.vikt.service.PropertiesService;
import com.gdn.vikt.service.impl.PropertiesServiceImpl;
import com.gdn.vikt.util.StringConstant;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * @author Rendi Januar
 */
public class OutputController implements Initializable {

    @FXML
    private TextField fieldOutputTemplate;

    @FXML
    private CheckBox checkBoxDebug;

    private AppProperties appProperties=AppProperties.getInstance();

    private PropertiesService propertiesService= PropertiesServiceImpl.getInstance();

    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle){
        fieldOutputTemplate.textProperty().addListener(new TemplateFieldListener(fieldOutputTemplate,
                StringConstant.REPLACE_OUTPUT));
        checkBoxDebug.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
                appProperties.setDebug(newValue);
            }
        });
        setValueFromAppProperties();
    }

    @FXML
    private void saveUpdateAction(ActionEvent event) throws Exception {
        appProperties.setTemplateOutput(fieldOutputTemplate.getText());
        appProperties.setDebug(checkBoxDebug.isSelected());
        propertiesService.updateAppProperties(appProperties);
    }

    public void setValueFromAppProperties(){
        fieldOutputTemplate.setText(appProperties.getTemplateOutput());
        checkBoxDebug.setSelected(appProperties.isDebug());
    }
}
