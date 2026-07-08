package com.gdn.vikt.service.impl;

import com.gdn.vikt.model.AppProperties;
import com.gdn.vikt.model.Notification;
import com.gdn.vikt.service.PropertiesService;
import com.gdn.vikt.util.PropertiesConstant;
import com.gdn.vikt.util.SerialConstant;
import com.gdn.vikt.util.SerialUtil;
import com.gdn.vikt.util.StringConstant;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * @author Rendi Januar
 */
public class PropertiesServiceImpl implements PropertiesService {

    private File fileProperties;

    private static PropertiesServiceImpl instance;

    public static PropertiesServiceImpl getInstance(){
        if(instance==null){
            synchronized (PropertiesServiceImpl.class){
                if(instance==null){
                    instance=new PropertiesServiceImpl();
                }
            }
        }
        return instance;
    }

    private PropertiesServiceImpl(){
        fileProperties = new File(System.getProperty("user.dir"),"//config//"+
                PropertiesConstant.NAME_PROPERTIES_FILE);
    }

    @Override
    public void setupAppProperties(){
        AppProperties appProperties=AppProperties.getInstance();
        Properties properties= new Properties();
        try {
            if(!fileProperties.exists()){
                checkConfigFolder();
                createDefaultProperties(properties);
            }else{
                properties.load(new FileInputStream(fileProperties));
            }
            insertAppProperties(appProperties,properties);
        } catch (Exception e) {
            Notification.appendNotificationData(e.getMessage());
        }
    }

    @Override
    public void updateAppProperties(AppProperties appProperties) throws IOException {
        Properties properties= new Properties();
        updateInputProperties(properties,appProperties);
        updateProcessProperties(properties,appProperties);
        updateOutputProperties(properties,appProperties);
        properties.store(new FileOutputStream(fileProperties), PropertiesConstant.COMMENT_FILE);
    }

    private void updateInputProperties(Properties properties,AppProperties appProperties){
        properties.setProperty(PropertiesConstant.PORT_KEY, appProperties.getPort());
        properties.setProperty(PropertiesConstant.BIT_RATE_KEY, String.valueOf(appProperties.getBitRate()));
        properties.setProperty(PropertiesConstant.DATA_BIT_KEY, String.valueOf(appProperties.getDataBit()));
        properties.setProperty(PropertiesConstant.STOP_BIT_KEY, String.valueOf(appProperties.getStopBit()));
        properties.setProperty(PropertiesConstant.PARITY_KEY,String.valueOf(appProperties.getParity()));
    }

    private void updateProcessProperties(Properties properties,AppProperties appProperties){
        properties.setProperty(PropertiesConstant.INTERVAL_KEY, String.valueOf(appProperties.getInterval()));
        properties.setProperty(PropertiesConstant.REPETITION_KEY, String.valueOf(appProperties.getRepetition()));
        properties.setProperty(PropertiesConstant.DECIMAL_PLACE_KEY, String.valueOf(appProperties.getDecimalPlace()));
        properties.setProperty(PropertiesConstant.ROUND_MODE_KEY, String.valueOf(appProperties.getRoundMode()));
    }

    private void updateOutputProperties(Properties properties,AppProperties appProperties){
        properties.setProperty(PropertiesConstant.TEMPLATE_OUTPUT_KEY, appProperties.getTemplateOutput());
    }

    private void createDefaultProperties(Properties properties) throws IOException {
        insertDefaultInputProperties(properties);
        insertDefaultProcessProperties(properties);
        insertDefaultOutputProperties(properties);
        fileProperties.setReadable(true);
        fileProperties.setWritable(true);
        properties.store(new FileOutputStream(fileProperties), PropertiesConstant.COMMENT_FILE);
    }

    private void insertDefaultInputProperties(Properties properties){
        properties.setProperty(PropertiesConstant.PORT_KEY, SerialUtil.getFirstSerialPortId());
        properties.setProperty(PropertiesConstant.BIT_RATE_KEY, String.valueOf(SerialConstant.DEFAULT_BIT_RATE));
        properties.setProperty(PropertiesConstant.DATA_BIT_KEY, String.valueOf(SerialConstant.DEFAULT_DATA_BITS));
        properties.setProperty(PropertiesConstant.STOP_BIT_KEY, String.valueOf(SerialConstant.DEFAULT_STOP_BITS));
        properties.setProperty(PropertiesConstant.PARITY_KEY,String.valueOf(SerialConstant.DEFAULT_PARITY));
    }

    private void insertDefaultProcessProperties(Properties properties){
        properties.setProperty(PropertiesConstant.INTERVAL_KEY, String.valueOf(SerialConstant.DEFAULT_INTERVAL));
        properties.setProperty(PropertiesConstant.REPETITION_KEY, String.valueOf(SerialConstant.DEFAULT_REPETITION));
        properties.setProperty(PropertiesConstant.DECIMAL_PLACE_KEY, String.valueOf(SerialConstant.DEFAULT_DECIMAL_PLACE));
        properties.setProperty(PropertiesConstant.ROUND_MODE_KEY, String.valueOf(SerialConstant.DEFAULT_ROUND_MODE));
    }

    private void insertDefaultOutputProperties(Properties properties){
        properties.setProperty(PropertiesConstant.TEMPLATE_OUTPUT_KEY, StringConstant.REPLACE_OUTPUT);
    }

    private void insertAppProperties(AppProperties appProperties,Properties properties){
        insertAppPropertiesInput(appProperties,properties);
        insertAppPropertiesProcess(appProperties,properties);
        insertAppPropertiesOutput(appProperties,properties);
    }

    private void insertAppPropertiesInput(AppProperties appProperties,Properties properties){
        appProperties.setPort(properties.getProperty(PropertiesConstant.PORT_KEY));
        appProperties.setBitRate(Integer.valueOf(properties.getProperty(PropertiesConstant.BIT_RATE_KEY)));
        appProperties.setDataBit(Integer.valueOf(properties.getProperty(PropertiesConstant.DATA_BIT_KEY)));
        appProperties.setStopBit(Integer.valueOf(properties.getProperty(PropertiesConstant.STOP_BIT_KEY)));
        appProperties.setParity(Integer.valueOf(properties.getProperty(PropertiesConstant.PARITY_KEY)));
    }

    private void insertAppPropertiesProcess(AppProperties appProperties,Properties properties){
        appProperties.setInterval(Integer.valueOf(properties.getProperty(PropertiesConstant.INTERVAL_KEY)));
        appProperties.setRepetition(Integer.valueOf(properties.getProperty(PropertiesConstant.REPETITION_KEY)));
        appProperties.setDecimalPlace(Integer.valueOf(properties.getProperty(PropertiesConstant.DECIMAL_PLACE_KEY)));
        appProperties.setRoundMode(Integer.valueOf(properties.getProperty(PropertiesConstant.ROUND_MODE_KEY)));
    }

    private void insertAppPropertiesOutput(AppProperties appProperties,Properties properties){
        appProperties.setTemplateOutput(properties.getProperty(PropertiesConstant.TEMPLATE_OUTPUT_KEY));
    }

    private void checkConfigFolder(){
        File configFolder=new File(System.getProperty("user.dir"),PropertiesConstant.CONFIG_FOLDER);
        if(!configFolder.exists()){
            configFolder.mkdir();
        }
    }
}
