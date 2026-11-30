package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fx5 extends sm1 {
    private static final fx5 DEFAULT_INSTANCE;
    public static final int ORDER_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int SORT_TYPE_FIELD_NUMBER = 1;
    private int order_;
    private int sortType_;

    static {
        fx5 fx5Var = new fx5();
        DEFAULT_INSTANCE = fx5Var;
        sm1.j(fx5.class, fx5Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (on.a[lc1Var.ordinal()]) {
            case 1:
                return new fx5();
            case 2:
                return new an5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\f", new Object[]{"sortType_", "order_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (fx5.class) {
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
