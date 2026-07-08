package com.gdn.vikt.listener;

import com.gdn.vikt.util.StringConstant;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.TextField;

/**
 * @author Rendi Januar
 */
public class TemplateFieldListener implements ChangeListener<String> {
    private final TextField textField;
    private String requiredTemplate;

    public TemplateFieldListener(TextField textField,String requiredTemplate){
        this.textField=textField;
        this.requiredTemplate=requiredTemplate;
    }

    @Override
    public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
        if(!newValue.contains(requiredTemplate)){
            Platform.runLater(() -> {
                this.textField.setText(StringConstant.REPLACE_OUTPUT);
            });
        }
    }
}
