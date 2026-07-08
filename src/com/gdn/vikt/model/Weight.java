package com.gdn.vikt.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * @author Rendi Januar
 */
public class Weight {
    private static StringProperty weightData= new SimpleStringProperty();

    public static StringProperty weightDataProperty(){
        return weightData;
    }

    public static void updateWeightData(String weightDataString) {
        weightData.set(weightDataString);
    }

}
