package com.gdn.vikt.service.impl;

import com.gdn.vikt.model.AppProperties;
import com.gdn.vikt.model.Notification;
import com.gdn.vikt.model.Weight;
import com.gdn.vikt.service.CoreService;
import com.gdn.vikt.util.StringConstant;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/**
 * @author Rendi Januar
 */
public class CoreServiceImpl implements CoreService {
    private static CoreServiceImpl instance;

    private AppProperties appProperties = AppProperties.getInstance();

    private int repetition=0;

    private double lastWeight=0;

    public static CoreServiceImpl getInstance(){
        if(instance==null){
            synchronized (CoreServiceImpl.class){
                if(instance==null){
                    instance=new CoreServiceImpl();
                }
            }
        }
        return instance;
    }

    @Override
    public void processStreamData(String dataInput){
        String input= dataInput.isEmpty()?"0":dataInput;
        double currentWeight=getFirstWeightFromString(input);
        StringBuilder sb=new StringBuilder();
        sb.append("Data input: ").append(dataInput);
        sb.append(Notification.NEW_LINE).append("Data current weight: ").append(currentWeight);
        if(currentWeight!=0){
            if(lastWeight==currentWeight){
                repetition++;
                if(repetition>=appProperties.getRepetition()){
                    String resultString=toStringNumberFormat(currentWeight);
                    sb.append(Notification.NEW_LINE).append("Weight to clipboard : ").append(resultString);
                    Weight.updateWeightData(resultString);
                    repetition=appProperties.getRepetition();
                }
            }else{
                repetition=0;
            }
            lastWeight=currentWeight;
        }
        if(appProperties.isDebug()) {
            Notification.appendNotificationData(sb.toString());
        }
    }

    private double getFirstWeightFromString(String dataString){
        double resultDouble;
        try{
            resultDouble = Double.parseDouble(dataString.replaceAll("[^0-9\\.]+",""));
        }catch(Exception e){
            resultDouble=0;
        }

        return resultDouble;
    }

    public String toStringNumberFormat(double value) {
        BigDecimal bigDecimal = new BigDecimal(value).setScale(appProperties.getDecimalPlace(),
                RoundingMode.valueOf(appProperties.getRoundMode()));

        DecimalFormat decimalFormat= new DecimalFormat(getFormatDecimal(appProperties.getDecimalPlace()));

        String result=appProperties.getTemplateOutput().replace(StringConstant.REPLACE_OUTPUT,
                decimalFormat.format(bigDecimal.doubleValue()));

        return result;
    }

    private String getFormatDecimal(int lengthDecimal) {
        StringBuilder sbFormat=new StringBuilder();
        sbFormat.append("0");
        for(int i=0;i<lengthDecimal;i++){
            if(i==0){
                sbFormat.append(".0");
            }else{
                sbFormat.append("0");
            }
        }
        return sbFormat.toString();
    }
}
