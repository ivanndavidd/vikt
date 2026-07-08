package com.gdn.vikt.util;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Rendi Januar
 */
public class ValidationUtil {

    public static boolean isObjectNull(Object obj){
        return obj==null;
    }

    public static boolean isArrayListEmpty(ArrayList arrayList){
        if(arrayList == null){
            return true;
        }else{
            return arrayList.isEmpty();
        }
    }

    public static boolean isListEmpty(List list){
        if(list == null){
            return true;
        }else{
            return list.isEmpty();
        }
    }
}
