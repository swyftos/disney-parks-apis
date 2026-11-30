package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aj0 extends sm1 {
    private static final aj0 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER;

    static {
        aj0 aj0Var = new aj0();
        DEFAULT_INSTANCE = aj0Var;
        sm1.j(aj0.class, aj0Var);
    }

    public static aj0 t() {
        return DEFAULT_INSTANCE;
    }

    public static a90 u() {
        return (a90) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ty.a[lc1Var.ordinal()]) {
            case 1:
                return new aj0();
            case 2:
                return new a90();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (aj0.class) {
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
