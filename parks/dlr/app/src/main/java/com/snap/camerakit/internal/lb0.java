package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lb0 extends sm1 {
    public static final int CONNECTIVITY_FIELD_NUMBER = 1;
    private static final lb0 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER;
    private int connectivity_;

    static {
        lb0 lb0Var = new lb0();
        DEFAULT_INSTANCE = lb0Var;
        sm1.j(lb0.class, lb0Var);
    }

    public static void s(lb0 lb0Var, f10 f10Var) {
        lb0Var.getClass();
        lb0Var.connectivity_ = f10Var.a();
    }

    public static lb0 v() {
        return DEFAULT_INSTANCE;
    }

    public static ig w() {
        return (ig) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new lb0();
            case 2:
                return new ig();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"connectivity_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (lb0.class) {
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

    public final f10 u() {
        f10 f10Var;
        int i = this.connectivity_;
        if (i == 0) {
            f10Var = f10.UNSET;
        } else if (i == 1) {
            f10Var = f10.MOBILE;
        } else if (i != 2) {
            f10Var = i != 3 ? null : f10.UNREACHABLE;
        } else {
            f10Var = f10.WIFI;
        }
        return f10Var == null ? f10.UNRECOGNIZED : f10Var;
    }
}
