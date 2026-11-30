package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i13 extends sm1 {
    public static final int ASSET_FIELD_NUMBER = 1;
    private static final i13 DEFAULT_INSTANCE;
    public static final int GEOCIRCLE_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int USAGETYPE_FIELD_NUMBER = 3;
    private qu5 asset_;
    private int fenceCase_ = 0;
    private Object fence_;
    private int usageType_;

    static {
        i13 i13Var = new i13();
        DEFAULT_INSTANCE = i13Var;
        sm1.j(i13.class, i13Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (xg2.a[lc1Var.ordinal()]) {
            case 1:
                return new i13();
            case 2:
                return new kr2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002<\u0000\u0003\f", new Object[]{"fence_", "fenceCase_", "asset_", yw5.class, "usageType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (i13.class) {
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
