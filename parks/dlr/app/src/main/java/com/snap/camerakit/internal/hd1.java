package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hd1 extends sm1 {
    private static final hd1 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int REMOTE_API_SPECS_FIELD_NUMBER = 1;
    private b75 remoteApiSpecs_ = mz.d;

    static {
        hd1 hd1Var = new hd1();
        DEFAULT_INSTANCE = hd1Var;
        sm1.j(hd1.class, hd1Var);
    }

    public static hd1 t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (lt0.a[lc1Var.ordinal()]) {
            case 1:
                return new hd1();
            case 2:
                return new g31();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"remoteApiSpecs_", vl4.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (hd1.class) {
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

    public final b75 u() {
        return this.remoteApiSpecs_;
    }
}
