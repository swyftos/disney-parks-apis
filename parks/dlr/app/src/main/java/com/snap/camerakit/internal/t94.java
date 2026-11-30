package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t94 extends sm1 {
    public static final int BOARD_FIELD_NUMBER = 4;
    public static final int BRAND_FIELD_NUMBER = 3;
    private static final t94 DEFAULT_INSTANCE;
    public static final int MANUFACTURER_FIELD_NUMBER = 2;
    public static final int MODEL_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER;
    private String model_ = Utils.Str.EMPTY_STRING;
    private String manufacturer_ = Utils.Str.EMPTY_STRING;
    private String brand_ = Utils.Str.EMPTY_STRING;
    private String board_ = Utils.Str.EMPTY_STRING;

    static {
        t94 t94Var = new t94();
        DEFAULT_INSTANCE = t94Var;
        sm1.j(t94.class, t94Var);
    }

    public static cz3 C() {
        return (cz3) DEFAULT_INSTANCE.n();
    }

    public static void s(t94 t94Var, String str) {
        t94Var.getClass();
        t94Var.model_ = str;
    }

    public static void t(t94 t94Var, String str) {
        t94Var.getClass();
        t94Var.manufacturer_ = str;
    }

    public static void u(t94 t94Var, String str) {
        t94Var.getClass();
        t94Var.brand_ = str;
    }

    public static void v(t94 t94Var, String str) {
        t94Var.getClass();
        t94Var.board_ = str;
    }

    public static t94 z() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.manufacturer_;
    }

    public final String B() {
        return this.model_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new t94();
            case 2:
                return new cz3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"model_", "manufacturer_", "brand_", "board_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (t94.class) {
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

    public final String x() {
        return this.board_;
    }

    public final String y() {
        return this.brand_;
    }
}
