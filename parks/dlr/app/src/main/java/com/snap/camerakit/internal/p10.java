package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p10 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    public static final int DAILY_SESSION_BUCKET_FIELD_NUMBER = 2;
    public static final int DAY_FIELD_NUMBER = 4;
    private static final p10 DEFAULT_INSTANCE;
    public static final int IS_FIRST_WITHIN_MONTH_FIELD_NUMBER = 3;
    public static final int MONTH_FIELD_NUMBER = 5;
    private static volatile cs0 PARSER = null;
    public static final int YEAR_FIELD_NUMBER = 6;
    private nz1 cameraKitEventBase_;
    private int dailySessionBucket_;
    private long day_;
    private boolean isFirstWithinMonth_;
    private long month_;
    private long year_;

    static {
        p10 p10Var = new p10();
        DEFAULT_INSTANCE = p10Var;
        sm1.j(p10.class, p10Var);
    }

    public static p10 C() {
        return DEFAULT_INSTANCE;
    }

    public static cr G() {
        return (cr) DEFAULT_INSTANCE.n();
    }

    public static void s(p10 p10Var, long j) {
        p10Var.month_ = j;
    }

    public static void t(p10 p10Var, zv1 zv1Var) {
        p10Var.getClass();
        p10Var.dailySessionBucket_ = zv1Var.a();
    }

    public static void u(p10 p10Var, nz1 nz1Var) {
        p10Var.getClass();
        p10Var.cameraKitEventBase_ = nz1Var;
    }

    public static void v(p10 p10Var, boolean z) {
        p10Var.isFirstWithinMonth_ = z;
    }

    public static void w(p10 p10Var, long j) {
        p10Var.year_ = j;
    }

    public static void x(p10 p10Var, long j) {
        p10Var.day_ = j;
    }

    public final zv1 A() {
        zv1 zv1Var;
        switch (this.dailySessionBucket_) {
            case 0:
                zv1Var = zv1.NO_SESSION_BUCKET;
                break;
            case 1:
                zv1Var = zv1.ONE_SESSION;
                break;
            case 2:
                zv1Var = zv1.TWO_SESSION;
                break;
            case 3:
                zv1Var = zv1.THREE_SESSION;
                break;
            case 4:
                zv1Var = zv1.FOUR_SESSION;
                break;
            case 5:
                zv1Var = zv1.FIVE_SESSION;
                break;
            case 6:
                zv1Var = zv1.SIX_SESSION;
                break;
            case 7:
                zv1Var = zv1.SEVEN_SESSION;
                break;
            case 8:
                zv1Var = zv1.EIGHT_SESSION;
                break;
            case 9:
                zv1Var = zv1.NINE_SESSION;
                break;
            case 10:
                zv1Var = zv1.TEN_OR_MORE_SESSION;
                break;
            default:
                zv1Var = null;
                break;
        }
        return zv1Var == null ? zv1.UNRECOGNIZED : zv1Var;
    }

    public final long B() {
        return this.day_;
    }

    public final boolean D() {
        return this.isFirstWithinMonth_;
    }

    public final long E() {
        return this.month_;
    }

    public final long F() {
        return this.year_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ng.a[lc1Var.ordinal()]) {
            case 1:
                return new p10();
            case 2:
                return new cr();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u0007\u0004\u0003\u0005\u0003\u0006\u0003", new Object[]{"cameraKitEventBase_", "dailySessionBucket_", "isFirstWithinMonth_", "day_", "month_", "year_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (p10.class) {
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

    public final nz1 z() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }
}
