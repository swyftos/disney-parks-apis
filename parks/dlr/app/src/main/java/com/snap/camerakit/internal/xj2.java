package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xj2 extends sm1 {
    public static final int AVAILABLE_BYTES_FIELD_NUMBER = 3;
    private static final xj2 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int TAG_FIELD_NUMBER = 1;
    public static final int TOTAL_BYTES_FIELD_NUMBER = 2;
    private long availableBytes_;
    private String tag_ = Utils.Str.EMPTY_STRING;
    private long totalBytes_;

    static {
        xj2 xj2Var = new xj2();
        DEFAULT_INSTANCE = xj2Var;
        sm1.j(xj2.class, xj2Var);
    }

    public static x92 A() {
        return (x92) DEFAULT_INSTANCE.n();
    }

    public static void s(xj2 xj2Var, long j) {
        xj2Var.totalBytes_ = j;
    }

    public static void t(xj2 xj2Var, String str) {
        xj2Var.getClass();
        xj2Var.tag_ = str;
    }

    public static void u(xj2 xj2Var, long j) {
        xj2Var.availableBytes_ = j;
    }

    public static xj2 x() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new xj2();
            case 2:
                return new x92();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0003\u0003\u0003", new Object[]{"tag_", "totalBytes_", "availableBytes_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (xj2.class) {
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

    public final long w() {
        return this.availableBytes_;
    }

    public final String y() {
        return this.tag_;
    }

    public final long z() {
        return this.totalBytes_;
    }
}
