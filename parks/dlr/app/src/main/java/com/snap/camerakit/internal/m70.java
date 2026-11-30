package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m70 extends sm1 {
    private static final m70 DEFAULT_INSTANCE;
    public static final int METRICS_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private b75 metrics_ = mz.d;

    static {
        m70 m70Var = new m70();
        DEFAULT_INSTANCE = m70Var;
        sm1.j(m70.class, m70Var);
    }

    public static void s(m70 m70Var, ArrayList arrayList) {
        b75 b75Var = m70Var.metrics_;
        if (!((a91) b75Var).a) {
            int size = b75Var.size();
            m70Var.metrics_ = b75Var.c(size == 0 ? 10 : size * 2);
        }
        t40.d(arrayList, m70Var.metrics_);
    }

    public static cx u() {
        return (cx) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (nm.a[lc1Var.ordinal()]) {
            case 1:
                return new m70();
            case 2:
                return new cx();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"metrics_", j2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (m70.class) {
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
