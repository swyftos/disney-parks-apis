package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xj5 extends sm1 {
    private static final xj5 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_ = Utils.Str.EMPTY_STRING;
    private cy3 value_ = cy3.b;

    static {
        xj5 xj5Var = new xj5();
        DEFAULT_INSTANCE = xj5Var;
        sm1.j(xj5.class, xj5Var);
    }

    public static void s(xj5 xj5Var, a33 a33Var) {
        xj5Var.getClass();
        xj5Var.value_ = a33Var;
    }

    public static void t(xj5 xj5Var, String str) {
        xj5Var.getClass();
        xj5Var.typeUrl_ = str;
    }

    public static yz4 x() {
        return (yz4) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (yp4.a[lc1Var.ordinal()]) {
            case 1:
                return new xj5();
            case 2:
                return new yz4();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (xj5.class) {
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

    public final String v() {
        return this.typeUrl_;
    }

    public final cy3 w() {
        return this.value_;
    }
}
