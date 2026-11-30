package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bt4 extends sm1 {
    private static final bt4 DEFAULT_INSTANCE;
    public static final int GEO_KEY_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private uc1 geoKey_;

    static {
        bt4 bt4Var = new bt4();
        DEFAULT_INSTANCE = bt4Var;
        sm1.j(bt4.class, bt4Var);
    }

    public static bt4 s(byte[] bArr) {
        return (bt4) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    public static bt4 u() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (on.a[lc1Var.ordinal()]) {
            case 1:
                return new bt4();
            case 2:
                return new ej4();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"geoKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (bt4.class) {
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
