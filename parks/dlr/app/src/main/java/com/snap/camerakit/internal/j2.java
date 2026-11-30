package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j2 extends sm1 {
    public static final int COUNT_FIELD_NUMBER = 3;
    private static final j2 DEFAULT_INSTANCE;
    public static final int HISTOGRAM_FIELD_NUMBER = 5;
    public static final int LATENCY_MILLIS_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 2;
    private Object metric_;
    private nk4 timestamp_;
    private int metricCase_ = 0;
    private String name_ = Utils.Str.EMPTY_STRING;

    static {
        j2 j2Var = new j2();
        DEFAULT_INSTANCE = j2Var;
        sm1.j(j2.class, j2Var);
    }

    public static vh4 F() {
        return (vh4) DEFAULT_INSTANCE.n();
    }

    public static j2 s(byte[] bArr) {
        return (j2) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    public static void t(j2 j2Var, long j) {
        j2Var.metricCase_ = 4;
        j2Var.metric_ = Long.valueOf(j);
    }

    public static void u(j2 j2Var, nk4 nk4Var) {
        j2Var.getClass();
        j2Var.timestamp_ = nk4Var;
    }

    public static void v(j2 j2Var, String str) {
        j2Var.getClass();
        str.getClass();
        j2Var.name_ = str;
    }

    public static void w(j2 j2Var, long j) {
        j2Var.metricCase_ = 5;
        j2Var.metric_ = Long.valueOf(j);
    }

    public static void x(j2 j2Var, long j) {
        j2Var.metricCase_ = 3;
        j2Var.metric_ = Long.valueOf(j);
    }

    public final long A() {
        if (this.metricCase_ == 5) {
            return ((Long) this.metric_).longValue();
        }
        return 0L;
    }

    public final long B() {
        if (this.metricCase_ == 4) {
            return ((Long) this.metric_).longValue();
        }
        return 0L;
    }

    public final yv5 C() {
        int i = this.metricCase_;
        if (i == 0) {
            return yv5.METRIC_NOT_SET;
        }
        if (i == 3) {
            return yv5.COUNT;
        }
        if (i == 4) {
            return yv5.LATENCY_MILLIS;
        }
        if (i != 5) {
            return null;
        }
        return yv5.HISTOGRAM;
    }

    public final String D() {
        return this.name_;
    }

    public final nk4 E() {
        nk4 nk4Var = this.timestamp_;
        return nk4Var == null ? nk4.v() : nk4Var;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (u54.a[lc1Var.ordinal()]) {
            case 1:
                return new j2();
            case 2:
                return new vh4();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\t\u00036\u0000\u00046\u0000\u00055\u0000", new Object[]{"metric_", "metricCase_", "name_", "timestamp_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (j2.class) {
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

    public final long z() {
        if (this.metricCase_ == 3) {
            return ((Long) this.metric_).longValue();
        }
        return 0L;
    }
}
