package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wo3 extends sm1 {
    public static final int CORES_COUNT_FIELD_NUMBER = 2;
    private static final wo3 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int TAG_FIELD_NUMBER = 1;
    private int coresCount_;
    private String tag_ = Utils.Str.EMPTY_STRING;

    static {
        wo3 wo3Var = new wo3();
        DEFAULT_INSTANCE = wo3Var;
        sm1.j(wo3.class, wo3Var);
    }

    public static void s(wo3 wo3Var, int i) {
        wo3Var.coresCount_ = i;
    }

    public static void t(wo3 wo3Var, String str) {
        wo3Var.getClass();
        wo3Var.tag_ = str;
    }

    public static wo3 w() {
        return DEFAULT_INSTANCE;
    }

    public static ae3 y() {
        return (ae3) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new wo3();
            case 2:
                return new ae3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u000b", new Object[]{"tag_", "coresCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (wo3.class) {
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

    public final int v() {
        return this.coresCount_;
    }

    public final String x() {
        return this.tag_;
    }
}
