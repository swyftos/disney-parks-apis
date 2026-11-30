package com.disney.wdpro.myplanrevamp.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MyPlanAnalyticsConstants {
    public static final String ACTION_TAP_All = "All";
    public static final String ACTION_TAP_COUPON = "CPN";
    public static final String ACTION_TAP_EPEP = "EPEP";
    public static final String ACTION_TAP_FP_AND_DPA = "FPAndDPA";
    public static final String ACTION_TAP_MP = "MP";
    public static final String ACTION_TAP_TICKET_AND_PASS = "TksAndPass";
    public static final String ACTION_TPA_HOTEL = "Hotel";
    public static final String COMMA = ",";
    public static final String ENGLISH_AFTERNOON = "Afternoon";
    public static final String ENGLISH_AM = "AM";
    public static final String ENGLISH_EVENING = "Evening";
    public static final String ENGLISH_MORNING = "Morning";
    public static final String ENGLISH_PM = "PM";
    public static final String SIMPLIFIED_CHINESE_AM = "上午";
    public static final String SIMPLIFIED_CHINESE_NIGHT = "晚上";
    public static final String SIMPLIFIED_CHINESE_PM = "下午";
    public static final String STATE_MY_PLANS_ALL = "content/myplans/all";
    public static final String STATE_MY_PLANS_COUPON = "content/myplans/coupon";
    public static final String STATE_MY_PLANS_EPEP = "content/myplans/epep";
    public static final String STATE_MY_PLANS_FP_AND_DPA = "content/myplans/fpanddpa";
    public static final String STATE_MY_PLANS_HOTEL = "content/myplans/hotel";
    public static final String STATE_MY_PLANS_MP = "content/myplans/magicpass";
    public static final String STATE_MY_PLANS_TICKETS_AND_PASSES = "content/myplans/ticketsandpasses";
    private static final Map<String, String> conflictAnalyticsCNPeriodStrings;
    private static final Map<String, String> conflictAnalyticsCNTimeStrings;
    private static final Map<String, String> conflictAnalyticsStrings;
    private static final Map<String, Integer> conflictCounts;

    static {
        HashMap map = new HashMap();
        conflictCounts = map;
        HashMap map2 = new HashMap();
        conflictAnalyticsStrings = map2;
        HashMap map3 = new HashMap();
        conflictAnalyticsCNPeriodStrings = map3;
        HashMap map4 = new HashMap();
        conflictAnalyticsCNTimeStrings = map4;
        map.put("BEFORE_SELECTION_TIME", 0);
        map.put("NOT_ENTERED_PARK", 0);
        map.put("NO_PARK_ADMISSION", 0);
        map.put("WRONG_PARK_ENTRY", 0);
        map.put("INVALID_PARK_ADMISSION", 0);
        map.put("PARK_HOPPER", 0);
        map.put("DAILY_LIMIT_REACHED", 0);
        map.put("FP_LIMIT_REACHED", 0);
        map.put("EXISTING_EXPERIENCE", 0);
        map.put("ENTITLEMENT_OVERLAP", 0);
        map.put("FP_TIER_MAX_REACHED", 0);
        map2.put("BEFORE_SELECTION_TIME", "BeforeTime:%d,");
        map2.put("NOT_ENTERED_PARK", "NoEnter:%d,");
        map2.put("NO_PARK_ADMISSION", "NoAdmission:%d,");
        map2.put("WRONG_PARK_ENTRY", "WrongPark:%d,");
        map2.put("INVALID_PARK_ADMISSION", "InvalidPark:%d,");
        map2.put("PARK_HOPPER", "ParkHopper:%d,");
        map2.put("DAILY_LIMIT_REACHED", "DailyLimit:%d,");
        map2.put("EXISTING_EXPERIENCE", "Existing:%d,");
        map2.put("ENTITLEMENT_OVERLAP", "Entitlement:%d,");
        map2.put("FP_LIMIT_REACHED", "FPLimit:%d,");
        map2.put("FP_TIER_MAX_REACHED", "FPTier:%d,");
        map3.put(SIMPLIFIED_CHINESE_AM, ENGLISH_MORNING);
        map3.put(SIMPLIFIED_CHINESE_PM, ENGLISH_AFTERNOON);
        map3.put(SIMPLIFIED_CHINESE_NIGHT, ENGLISH_EVENING);
        map4.put(SIMPLIFIED_CHINESE_AM, ENGLISH_AM);
        map4.put(SIMPLIFIED_CHINESE_PM, ENGLISH_PM);
    }
}
