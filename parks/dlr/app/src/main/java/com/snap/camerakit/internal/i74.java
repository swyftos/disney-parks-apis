package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i74 extends sm1 {
    public static final int ACTIVE_LURE_FIELD_NUMBER = 2;
    public static final int CLOSEST_LURE_FIELD_NUMBER = 3;
    private static final i74 DEFAULT_INSTANCE;
    public static final int LOCATIONS_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private yw5 activeLure_;
    private yw5 closestLure_;
    private b75 locations_ = mz.d;

    static {
        i74 i74Var = new i74();
        DEFAULT_INSTANCE = i74Var;
        sm1.j(i74.class, i74Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (mm3.a[lc1Var.ordinal()]) {
            case 1:
                return new i74();
            case 2:
                return new pw3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002\t\u0003\t", new Object[]{"locations_", yw5.class, "activeLure_", "closestLure_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (i74.class) {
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
