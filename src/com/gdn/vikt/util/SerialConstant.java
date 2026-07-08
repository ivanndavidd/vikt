package com.gdn.vikt.util;

import com.gdn.vikt.model.Parity;
import com.gdn.vikt.model.RoundMode;
import com.gdn.vikt.model.StopBits;
import com.fazecast.jSerialComm.SerialPort;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Rendi Januar
 */
public class SerialConstant {

    public static final int DEFAULT_BIT_RATE= 2400;

    public static final int DEFAULT_DATA_BITS= 8;

    public static final int DEFAULT_STOP_BITS= SerialPort.ONE_STOP_BIT;

    public static final int DEFAULT_PARITY= SerialPort.NO_PARITY;

    public static final int DEFAULT_INTERVAL= 200;

    public static final int DEFAULT_REPETITION= 5;

    public static final int DEFAULT_DECIMAL_PLACE= 2;

    public static final int DEFAULT_ROUND_MODE= RoundingMode.HALF_UP.ordinal();

    public static final Integer[] LIST_BIT_RATE={110,150,300,600,1200,2400,4800,9600,19200,38400,57600,115200,230400};

    public static final Integer[] LIST_DATA_BITS={5,6,7,8};

    public static final List<StopBits> getListStopBits(){
        List<StopBits> listStopBits=new ArrayList<>();
        listStopBits.add(new StopBits(SerialPort.ONE_STOP_BIT,"1"));
        listStopBits.add(new StopBits(SerialPort.ONE_POINT_FIVE_STOP_BITS,"1.5"));
        listStopBits.add(new StopBits(SerialPort.TWO_STOP_BITS,"2"));
        return listStopBits;
    }

    public static final List<Parity> getListParity(){
        List<Parity> listParity=new ArrayList<>();
        listParity.add(new Parity(SerialPort.NO_PARITY,"None"));
        listParity.add(new Parity(SerialPort.ODD_PARITY,"Odd"));
        listParity.add(new Parity(SerialPort.EVEN_PARITY,"Even"));
        listParity.add(new Parity(SerialPort.MARK_PARITY,"Mark"));
        listParity.add(new Parity(SerialPort.SPACE_PARITY,"Space"));
        return listParity;
    }

    public static final List<RoundMode> getListRoundMode(){
        List<RoundMode> listRoundMode=new ArrayList<>();
        listRoundMode.add(new RoundMode(RoundingMode.DOWN.ordinal(),RoundingMode.DOWN.name()));
        listRoundMode.add(new RoundMode(RoundingMode.HALF_DOWN.ordinal(),RoundingMode.HALF_DOWN.name()));
        listRoundMode.add(new RoundMode(RoundingMode.HALF_UP.ordinal(),RoundingMode.HALF_UP.name()));
        listRoundMode.add(new RoundMode(RoundingMode.UP.ordinal(),RoundingMode.UP.name()));
        return listRoundMode;
    }
}
