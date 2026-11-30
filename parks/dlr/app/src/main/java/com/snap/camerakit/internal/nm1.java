package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nm1 extends sm1 {
    private static final nm1 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int STORE_FIELD_NUMBER = 1;
    private cy3 store_ = cy3.b;

    static {
        nm1 nm1Var = new nm1();
        DEFAULT_INSTANCE = nm1Var;
        sm1.j(nm1.class, nm1Var);
    }

    public static void s(nm1 nm1Var, a33 a33Var) {
        nm1Var.getClass();
        nm1Var.store_ = a33Var;
    }

    public static gc1 u() {
        return (gc1) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (g21.a[lc1Var.ordinal()]) {
            case 1:
                return new nm1();
            case 2:
                return new gc1();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"store_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (nm1.class) {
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
