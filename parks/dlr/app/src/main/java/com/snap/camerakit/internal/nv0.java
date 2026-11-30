package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nv0 extends sm1 {
    public static final int API_SPEC_IDS_FIELD_NUMBER = 1;
    private static final nv0 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER;
    private b75 apiSpecIds_ = mz.d;

    static {
        nv0 nv0Var = new nv0();
        DEFAULT_INSTANCE = nv0Var;
        sm1.j(nv0.class, nv0Var);
    }

    public static nv0 s(byte[] bArr) {
        return (nv0) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (bb0.a[lc1Var.ordinal()]) {
            case 1:
                return new nv0();
            case 2:
                return new zk0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"apiSpecIds_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (nv0.class) {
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
        return this.apiSpecIds_;
    }
}
