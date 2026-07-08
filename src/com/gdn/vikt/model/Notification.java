package com.gdn.vikt.model;

import com.gdn.vikt.util.StringConstant;
import com.gdn.vikt.util.ValidationUtil;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * @author Rendi Januar
 */
public final class Notification {
    private static final StringProperty NOTIFICATION_DATA= new SimpleStringProperty();

    public static final String NEW_LINE = System.getProperty("line.separator");

    public static StringProperty notificationDataProperty(){
        return NOTIFICATION_DATA;
    }

    public static void appendNotificationData(String data){
        StringBuilder sb=new StringBuilder();
        sb.append(getNotificationData()).append(NEW_LINE).append(data);
        NOTIFICATION_DATA.set(sb.toString());
    }

    public static String getNotificationData(){
        return ValidationUtil.isObjectNull(NOTIFICATION_DATA.get())?
                StringConstant.INITIAL_START:NOTIFICATION_DATA.get() ;
    }

    public static void clearNotificationData(){
        NOTIFICATION_DATA.set(StringConstant.EMPTY_STRING);
    }
}
