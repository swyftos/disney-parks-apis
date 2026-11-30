package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cd5 extends sm1 {
    private static final cd5 DEFAULT_INSTANCE;
    public static final int FILTERWEIGHTS_FIELD_NUMBER = 5;
    public static final int GPSSTABILIZATIONWAITMS_FIELD_NUMBER = 3;
    public static final int LIGHTINGCONDITION_FIELD_NUMBER = 7;
    public static final int MAXDISTANCEFROMLOCATIONMETERS_FIELD_NUMBER = 2;
    public static final int METADATA_FIELD_NUMBER = 1;
    public static final int MINMARKERSWITCHINTERVALMS_FIELD_NUMBER = 6;
    public static final int MODERATIONMARKERDISTANCETHRESHOLDMETERS_FIELD_NUMBER = 4;
    private static volatile cs0 PARSER;
    private sr3 filterWeights_;
    private int gpsStabilizationWaitMs_;
    private int maxDistanceFromLocationMeters_;
    private int minMarkerSwitchIntervalMs_;
    private int moderationMarkerDistanceThresholdMeters_;
    private b75 metadata_ = mz.d;
    private String lightingCondition_ = Utils.Str.EMPTY_STRING;

    static {
        cd5 cd5Var = new cd5();
        DEFAULT_INSTANCE = cd5Var;
        sm1.j(cd5.class, cd5Var);
    }

    public static cd5 t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ct4.a[lc1Var.ordinal()]) {
            case 1:
                return new cd5();
            case 2:
                return new f35();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u001b\u0002\u000b\u0003\u000b\u0004\u000b\u0005\t\u0006\u000b\u0007Ȉ", new Object[]{"metadata_", i13.class, "maxDistanceFromLocationMeters_", "gpsStabilizationWaitMs_", "moderationMarkerDistanceThresholdMeters_", "filterWeights_", "minMarkerSwitchIntervalMs_", "lightingCondition_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (cd5.class) {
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
