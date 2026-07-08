package com.gdn.vikt.model;

import com.gdn.vikt.service.CoreService;
import com.gdn.vikt.service.impl.CoreServiceImpl;
import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.fazecast.jSerialComm.SerialPortEvent;

/**
 * @author Rendi Januar
 */
public class SerialReader implements SerialPortDataListener {
    private CoreService coreService= CoreServiceImpl.getInstance();
    private AppProperties appProperties=AppProperties.getInstance();
    private long endTimeMillis;
    private static final int CONVERT_NANO_MILLIS=1000000;
    private StringBuilder dataBuffer=new StringBuilder();

    public SerialReader(){
        this.endTimeMillis=(System.nanoTime()/CONVERT_NANO_MILLIS)+appProperties.getInterval();
    }

    @Override
    public int getListeningEvents(){
        return SerialPort.LISTENING_EVENT_DATA_AVAILABLE;
    }

    @Override
    public void serialEvent(SerialPortEvent oEvent){
        long currentTimeMillis=System.nanoTime()/CONVERT_NANO_MILLIS;
        try {
            SerialPort port=oEvent.getSerialPort();
            int available=port.bytesAvailable();
            if(available>0){
                byte[] buffer=new byte[available];
                int bytesRead=port.readBytes(buffer,available);
                if(bytesRead>0){
                    dataBuffer.append(new String(buffer,0,bytesRead));
                }
            }
            if(currentTimeMillis >= this.endTimeMillis && dataBuffer.length()>0) {
                String rawData=dataBuffer.toString();
                String[] result=extractLatestValue(rawData);
                String inputLine=result[0];
                String remainder=result[1];
                if(!inputLine.isEmpty()){
                    coreService.processStreamData(inputLine);
                }
                dataBuffer.setLength(0);
                if(!remainder.isEmpty()){
                    dataBuffer.append(remainder);
                }
                this.endTimeMillis = currentTimeMillis + appProperties.getInterval();
            }
        } catch (Exception e) {
            Notification.appendNotificationData(e.getMessage());
        }
    }

    // Returns [extractedValue, remainderForNextBuffer]
    private String[] extractLatestValue(String rawData){
        // Format Kenko: "=0000.00(kg)\n" — contains newline
        if(rawData.contains("\n")){
            String[] lines=rawData.split("\n");
            // Last element might be incomplete if no trailing newline
            String remainder="";
            if(!rawData.endsWith("\n")){
                remainder=lines[lines.length-1];
            }
            for(int i=lines.length-1;i>=0;i--){
                String line=lines[i].trim();
                if(!line.isEmpty() && !line.equals(remainder.trim())){
                    return new String[]{line,remainder};
                }
            }
            return new String[]{"",remainder};
        }
        // Format Sonic: "009.86= 009.86= 009.86=" — delimited by '='
        if(rawData.contains("=")){
            // Only use data up to the last '=' (complete values)
            int lastEquals=rawData.lastIndexOf('=');
            String completeData=rawData.substring(0,lastEquals);
            String remainder=rawData.substring(lastEquals+1).trim();

            String[] parts=completeData.split("=");
            for(int i=parts.length-1;i>=0;i--){
                String part=parts[i].trim();
                if(!part.isEmpty()){
                    return new String[]{part,remainder};
                }
            }
            return new String[]{"",remainder};
        }
        // Fallback: return raw data as-is
        return new String[]{rawData.trim(),""};
    }
}
