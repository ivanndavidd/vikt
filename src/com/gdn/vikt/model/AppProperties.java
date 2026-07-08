package com.gdn.vikt.model;

import com.gdn.vikt.util.SerialConstant;

/**
 * @author Rendi Januar
 */
public class AppProperties {

    private static AppProperties instance;

    private String port;

    private int bitRate;

    private int dataBit;

    private int stopBit;

    private int parity;

    private int interval;

    private int repetition;

    private int decimalPlace;

    private int roundMode;

    private String templateOutput;

    private boolean debug;

    private AppProperties(){
        this.debug=false;
    }

    public static AppProperties getInstance(){
        if(instance==null){
            synchronized (AppProperties.class){
                if(instance==null){
                    instance=new AppProperties();
                }
            }
        }
        return instance;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public int getBitRate() {
        return bitRate;
    }

    public void setBitRate(int bitRate) {
        this.bitRate = bitRate;
    }

    public int getDataBit() {
        return dataBit;
    }

    public void setDataBit(int dataBit) {
        this.dataBit = dataBit;
    }

    public int getStopBit() {
        return stopBit;
    }

    public void setStopBit(int stopBits) {
        this.stopBit = stopBits;
    }

    public int getParity() {
        return parity;
    }

    public void setParity(int parity) {
        this.parity = parity;
    }

    public int getInterval() {
        return interval;
    }

    public void setInterval(int interval) {
        this.interval = interval;
    }

    public boolean isDebug() {
        return debug;
    }

    public void setDebug(boolean debug) {
        this.debug = debug;
    }

    public int getRepetition() {
        return repetition;
    }

    public void setRepetition(int repetition) {
        this.repetition = repetition;
    }

    public int getDecimalPlace() {
        return decimalPlace;
    }

    public void setDecimalPlace(int decimalPlace) {
        this.decimalPlace = decimalPlace;
    }

    public int getRoundMode() {
        return roundMode;
    }

    public void setRoundMode(int roundMode) {
        this.roundMode = roundMode;
    }

    public String getTemplateOutput() {
        return templateOutput;
    }

    public void setTemplateOutput(String templateOutput) {
        this.templateOutput = templateOutput;
    }

}
