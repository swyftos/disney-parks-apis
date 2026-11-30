package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t11 extends sm1 {
    private static final t11 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int SERIALIZED_STORE_FIELD_NUMBER = 2;
    public static final int STORE_FIELD_NUMBER = 1;
    private wo store_ = wo.b;
    private cy3 serializedStore_ = cy3.b;

    static {
        t11 t11Var = new t11();
        DEFAULT_INSTANCE = t11Var;
        sm1.j(t11.class, t11Var);
    }

    public static t11 t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (dc.a[lc1Var.ordinal()]) {
            case 1:
                return new t11();
            case 2:
                return new jh0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u00012\u0002\n", new Object[]{"store_", vr0.a, "serializedStore_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (t11.class) {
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
