package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hn5 extends sm1 {
    private static final hn5 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER;

    static {
        hn5 hn5Var = new hn5();
        DEFAULT_INSTANCE = hn5Var;
        sm1.j(hn5.class, hn5Var);
    }

    public static hn5 t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (l35.a[lc1Var.ordinal()]) {
            case 1:
                return new hn5();
            case 2:
                return new jd5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (hn5.class) {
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
