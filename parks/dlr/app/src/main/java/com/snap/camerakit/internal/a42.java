package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a42 extends sm1 {
    public static final int APP_STATE_FIELD_NUMBER = 1;
    public static final int COF_EXECUTION_TRIGGER_DELAY_FROM_STARTUP_MS_FIELD_NUMBER = 7;
    public static final int COF_SYNC_TRIGGER_DELAY_FROM_STARTUP_MS_FIELD_NUMBER = 6;
    private static final a42 DEFAULT_INSTANCE;
    public static final int EDGE_METRO_CODE_FIELD_NUMBER = 14;
    public static final int EDGE_POSTAL_CODE_FIELD_NUMBER = 15;
    public static final int GET_SYNC_TRIGGER_TIME_SEC_FIELD_NUMBER = 8;
    public static final int INSTRUMENTATION_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER = null;
    public static final int PULSE_CITY_FIELD_NUMBER = 10;
    public static final int PULSE_COUNTRY_FIELD_NUMBER = 9;
    public static final int PULSE_METRO_CODE_FIELD_NUMBER = 12;
    public static final int PULSE_POSTAL_CODE_FIELD_NUMBER = 13;
    public static final int PULSE_REGION_FIELD_NUMBER = 11;
    public static final int SYNC_EXECUTION_BLIZZARD_SESSION_ID_FIELD_NUMBER = 5;
    public static final int SYNC_TRIGGER_BLIZZARD_SESSION_ID_FIELD_NUMBER = 4;
    public static final int TRIGGER_EVENT_TYPE_FIELD_NUMBER = 2;
    private int appState_;
    private long cofExecutionTriggerDelayFromStartupMs_;
    private long cofSyncTriggerDelayFromStartupMs_;
    private long getSyncTriggerTimeSec_;
    private int instrumentation_;
    private int triggerEventType_;
    private String syncTriggerBlizzardSessionId_ = Utils.Str.EMPTY_STRING;
    private String syncExecutionBlizzardSessionId_ = Utils.Str.EMPTY_STRING;
    private String pulseCountry_ = Utils.Str.EMPTY_STRING;
    private String pulseCity_ = Utils.Str.EMPTY_STRING;
    private String pulseRegion_ = Utils.Str.EMPTY_STRING;
    private String pulseMetroCode_ = Utils.Str.EMPTY_STRING;
    private String pulsePostalCode_ = Utils.Str.EMPTY_STRING;
    private String edgeMetroCode_ = Utils.Str.EMPTY_STRING;
    private String edgePostalCode_ = Utils.Str.EMPTY_STRING;

    static {
        a42 a42Var = new a42();
        DEFAULT_INSTANCE = a42Var;
        sm1.j(a42.class, a42Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (rj1.a[lc1Var.ordinal()]) {
            case 1:
                return new a42();
            case 2:
                return new ot1();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u000f\u0000\u0000\u0001\u000f\u000f\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f\u0004Ȉ\u0005Ȉ\u0006\u0003\u0007\u0003\b\u0003\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000eȈ\u000fȈ", new Object[]{"appState_", "triggerEventType_", "instrumentation_", "syncTriggerBlizzardSessionId_", "syncExecutionBlizzardSessionId_", "cofSyncTriggerDelayFromStartupMs_", "cofExecutionTriggerDelayFromStartupMs_", "getSyncTriggerTimeSec_", "pulseCountry_", "pulseCity_", "pulseRegion_", "pulseMetroCode_", "pulsePostalCode_", "edgeMetroCode_", "edgePostalCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (a42.class) {
                    try {
                        l21Var = PARSER;
                        if (l21Var == null) {
                            l21Var = new l21(DEFAULT_INSTANCE);
                            PARSER = l21Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return l21Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
