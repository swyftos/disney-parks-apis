package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wg2 extends sm1 {
    private static final wg2 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int X0_FIELD_NUMBER = 1;
    public static final int X1_FIELD_NUMBER = 3;
    public static final int Y0_FIELD_NUMBER = 2;
    public static final int Y1_FIELD_NUMBER = 4;
    private double x0_;
    private double x1_;
    private double y0_;
    private double y1_;

    static {
        wg2 wg2Var = new wg2();
        DEFAULT_INSTANCE = wg2Var;
        sm1.j(wg2.class, wg2Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (on.a[lc1Var.ordinal()]) {
            case 1:
                return new wg2();
            case 2:
                return new c72();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0000\u0002\u0000\u0003\u0000\u0004\u0000", new Object[]{"x0_", "y0_", "x1_", "y1_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (wg2.class) {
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
