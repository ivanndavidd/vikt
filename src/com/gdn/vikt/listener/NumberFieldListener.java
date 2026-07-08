package com.gdn.vikt.listener;

import com.gdn.vikt.util.StringConstant;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.TextField;

/**
 * @author Rendi Januar
 */
public class NumberFieldListener implements ChangeListener<String> {
    private final TextField textField;
    private int maxLength;

    public NumberFieldListener(TextField textField,int maxLength){
        this.textField=textField;
        this.maxLength=maxLength;
    }

    @Override
    public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
        if(newValue.length()<=maxLength){
            if (!newValue.matches("\\d*")) {
                Platform.runLater(() -> {
                    this.textField.setText(StringConstant.EMPTY_STRING);
                });
            }
        }else{
            Platform.runLater(() -> {
                this.textField.setText(oldValue);
            });
        }
    }
}
