package com.michaelflisar.lumberjack;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class T {
    private static HashMap mTimers = new HashMap();
    private static final TimerData mEmptyData = new TimerData();

    public static void start(Object obj) {
        clear(obj);
        mTimers.put(obj, new TimerData().start());
    }

    public static Long lap(Object obj) {
        return getTimer(obj).lap();
    }

    public static Long stop(Object obj) {
        return getTimer(obj).stop();
    }

    public static void clear(Object obj) {
        mTimers.remove(obj);
    }

    public static boolean exists(Object obj) {
        return mTimers.containsKey(obj);
    }

    public static String printAndLap(Object obj) {
        Long lLap = lap(obj);
        if (lLap == null) {
            return "NULL";
        }
        return "Lap = " + lLap + "ms";
    }

    public static String printAndStop(Object obj) {
        Long lStop = stop(obj);
        if (lStop == null) {
            return "NULL";
        }
        return "Total = " + lStop + "ms";
    }

    public static String printAndLapTotal(Object obj) {
        Long lLap = lap(obj);
        if (lLap == null) {
            return "NULL";
        }
        return "Total = " + getTimer(obj).getLastLapTotal().longValue() + "ms | Lap = " + lLap + "ms";
    }

    public static Long getStart(Object obj) {
        return ((TimerData) mTimers.get(obj)).getStart();
    }

    public static List<Long> getLaps(Object obj) {
        return ((TimerData) mTimers.get(obj)).getLaps();
    }

    public static Long getEnd(Object obj) {
        return ((TimerData) mTimers.get(obj)).getEnd();
    }

    private static final TimerData getTimer(Object obj) {
        TimerData timerData = (TimerData) mTimers.get(obj);
        return timerData == null ? mEmptyData : timerData;
    }
}
