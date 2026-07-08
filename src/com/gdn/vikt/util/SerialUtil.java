package com.gdn.vikt.util;

import com.gdn.vikt.model.Parity;
import com.gdn.vikt.model.Port;
import com.gdn.vikt.model.RoundMode;
import com.gdn.vikt.model.StopBits;
import com.fazecast.jSerialComm.SerialPort;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Rendi Januar
 */
public class SerialUtil {

    public static List<Port> getSerialPort(){
        List<Port> listPort= new ArrayList<Port>();

        SerialPort[] ports=SerialPort.getCommPorts();

        for(SerialPort port:ports){
            String namePort=port.getSystemPortName()+" - "+port.getDescriptivePortName();
            listPort.add(new Port(port.getSystemPortName(),namePort,0));
        }

        return listPort;
    }

    public static StopBits getStopBitsById(int searchId, List<StopBits> listStopBits) {
        return listStopBits.stream().filter(stopBits ->
                stopBits.getId()==searchId).findFirst().orElse(null);
    }

    public static Parity getParityById(int searchId, List<Parity> listParity) {
        return listParity.stream().filter(parity ->
                parity.getId()==searchId).findFirst().orElse(null);
    }

    public static Port getPortById(String searchId, List<Port> listPort) {
        return listPort.stream().filter(port ->
                port.getId().equals(searchId)).findFirst().orElse(null);
    }

    public static RoundMode getRoundModeById(int searchId, List<RoundMode> listRoundMode) {
        return listRoundMode.stream().filter(roundMode ->
                roundMode.getId()==searchId).findFirst().orElse(null);
    }

    public static String getFirstSerialPortId(){
        SerialPort[] ports=SerialPort.getCommPorts();
        if(ports.length>0){
            return ports[0].getSystemPortName();
        }
        return StringConstant.EMPTY_STRING;
    }
}
