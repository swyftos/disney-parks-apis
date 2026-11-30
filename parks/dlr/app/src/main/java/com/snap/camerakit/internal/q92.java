package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q92 extends sm1 {
    public static final int CHARGING_FIELD_NUMBER = 2;
    private static final q92 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int REMAINING_CAPACITY_FIELD_NUMBER = 1;
    private boolean charging_;
    private int remainingCapacity_;

    static {
        q92 q92Var = new q92();
        DEFAULT_INSTANCE = q92Var;
        sm1.j(q92.class, q92Var);
    }

    public static void s(q92 q92Var, int i) {
        q92Var.remainingCapacity_ = i;
    }

    public static void t(q92 q92Var, boolean z) {
        q92Var.charging_ = z;
    }

    public static q92 w() {
        return DEFAULT_INSTANCE;
    }

    public static oz1 y() {
        return (oz1) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new q92();
            case 2:
                return new oz1();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u0007", new Object[]{"remainingCapacity_", "charging_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (q92.class) {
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

    public final boolean v() {
        return this.charging_;
    }

    public final int x() {
        return this.remainingCapacity_;
    }
}
