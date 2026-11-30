package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gu2 extends sm1 {
    private static final gu2 DEFAULT_INSTANCE;
    public static final int GENERATED_AT_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER = null;
    public static final int RECORDS_FIELD_NUMBER = 2;
    private nk4 generatedAt_;
    private b75 records_ = mz.d;

    static {
        gu2 gu2Var = new gu2();
        DEFAULT_INSTANCE = gu2Var;
        sm1.j(gu2.class, gu2Var);
    }

    public static void s(gu2 gu2Var, nk4 nk4Var) {
        gu2Var.getClass();
        gu2Var.generatedAt_ = nk4Var;
    }

    public static void t(gu2 gu2Var, ArrayList arrayList) {
        b75 b75Var = gu2Var.records_;
        if (!((a91) b75Var).a) {
            int size = b75Var.size();
            gu2Var.records_ = b75Var.c(size == 0 ? 10 : size * 2);
        }
        t40.d(arrayList, gu2Var.records_);
    }

    public static qj2 v() {
        return (qj2) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new gu2();
            case 2:
                return new qj2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\t\u0002\u001b", new Object[]{"generatedAt_", "records_", tf1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (gu2.class) {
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
