package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class no3 extends sm1 {
    public static final int CAMERA_KIT_CONNECTED_LENSES_EVENT_BASE_FIELD_NUMBER = 1;
    private static final no3 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int SESSION_START_TIME_MS_FIELD_NUMBER = 2;
    public static final int SESSION_TOTAL_TIME_MS_FIELD_NUMBER = 3;
    private ql4 cameraKitConnectedLensesEventBase_;
    private double sessionStartTimeMs_;
    private double sessionTotalTimeMs_;

    static {
        no3 no3Var = new no3();
        DEFAULT_INSTANCE = no3Var;
        sm1.j(no3.class, no3Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (o33.a[lc1Var.ordinal()]) {
            case 1:
                return new no3();
            case 2:
                return new pd3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u0000\u0003\u0000", new Object[]{"cameraKitConnectedLensesEventBase_", "sessionStartTimeMs_", "sessionTotalTimeMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (no3.class) {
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
