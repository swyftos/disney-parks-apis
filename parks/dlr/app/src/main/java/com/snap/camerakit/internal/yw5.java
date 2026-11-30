package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yw5 extends sm1 {
    public static final int CENTER_FIELD_NUMBER = 2;
    private static final yw5 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int RADIUS_FIELD_NUMBER = 1;
    private id center_;
    private double radius_;

    static {
        yw5 yw5Var = new yw5();
        DEFAULT_INSTANCE = yw5Var;
        sm1.j(yw5.class, yw5Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (uc5.a[lc1Var.ordinal()]) {
            case 1:
                return new yw5();
            case 2:
                return new tm5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\t", new Object[]{"radius_", "center_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (yw5.class) {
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
