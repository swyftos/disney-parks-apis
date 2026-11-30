package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q40 extends sm1 {
    private static final q40 DEFAULT_INSTANCE;
    public static final int DISABLED_FIELD_NUMBER = 2;
    public static final int DOCUMENTS_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private boolean disabled_;
    private b75 documents_ = mz.d;

    static {
        q40 q40Var = new q40();
        DEFAULT_INSTANCE = q40Var;
        sm1.j(q40.class, q40Var);
    }

    public static q40 s(byte[] bArr) {
        return (q40) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (mj.a[lc1Var.ordinal()]) {
            case 1:
                return new q40();
            case 2:
                return new zt();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"documents_", i9.class, "disabled_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (q40.class) {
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

    public final boolean u() {
        return this.disabled_;
    }

    public final b75 v() {
        return this.documents_;
    }
}
