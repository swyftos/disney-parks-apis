package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bl0 extends sm1 {
    public static final int CAMERA_KIT_CONNECTED_LENSES_EVENT_BASE_FIELD_NUMBER = 1;
    private static final bl0 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER;
    private ql4 cameraKitConnectedLensesEventBase_;

    static {
        bl0 bl0Var = new bl0();
        DEFAULT_INSTANCE = bl0Var;
        sm1.j(bl0.class, bl0Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (w00.a[lc1Var.ordinal()]) {
            case 1:
                return new bl0();
            case 2:
                return new db0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"cameraKitConnectedLensesEventBase_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (bl0.class) {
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
