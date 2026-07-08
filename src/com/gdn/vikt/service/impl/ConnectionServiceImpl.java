package com.gdn.vikt.service.impl;

import com.gdn.vikt.model.Notification;
import com.gdn.vikt.model.AppProperties;
import com.gdn.vikt.model.SerialReader;
import com.gdn.vikt.service.ConnectionService;
import com.fazecast.jSerialComm.SerialPort;


/**
 * @author Rendi Januar
 */

public class ConnectionServiceImpl implements ConnectionService {

    private AppProperties appProperties = AppProperties.getInstance();

    private SerialPort serialPort;

    private static ConnectionServiceImpl instance;

    public static ConnectionServiceImpl getInstance(){
        if(instance==null){
            synchronized (ConnectionServiceImpl.class){
                if(instance==null){
                    instance=new ConnectionServiceImpl();
                }
            }
        }
        return instance;
    }

    @Override
    public void openConnection() throws Exception{
        String portName=appProperties.getPort();

        Notification.appendNotificationData("Open port :"+portName);

        serialPort=SerialPort.getCommPort(portName);
        serialPort.setBaudRate(appProperties.getBitRate());
        serialPort.setNumDataBits(appProperties.getDataBit());
        serialPort.setNumStopBits(appProperties.getStopBit());
        serialPort.setParity(appProperties.getParity());

        if(!serialPort.openPort()){
            Notification.appendNotificationData("Port in used !");
            return;
        }

        serialPort.addDataListener(new SerialReader());
    }

    @Override
    public void closeConnection(){
        if (serialPort != null && serialPort.isOpen()) {
            serialPort.removeDataListener();
            serialPort.closePort();
        }
    }

}
