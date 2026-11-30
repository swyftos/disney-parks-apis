package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a74 extends sm1 {
    private static final a74 DEFAULT_INSTANCE;
    public static final int GEO_DATA_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private b75 geoData_ = mz.d;

    static {
        a74 a74Var = new a74();
        DEFAULT_INSTANCE = a74Var;
        sm1.j(a74.class, a74Var);
    }

    public static a74 t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (on.a[lc1Var.ordinal()]) {
            case 1:
                return new a74();
            case 2:
                return new dw3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"geoData_", xs0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (a74.class) {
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
