package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wz5 extends sm1 {
    private static final wz5 DEFAULT_INSTANCE;
    public static final int LEVEL_FIELD_NUMBER = 1;
    public static final int MESSAGE_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER = null;
    public static final int TAG_FIELD_NUMBER = 2;
    private int level_;
    private String tag_ = Utils.Str.EMPTY_STRING;
    private String message_ = Utils.Str.EMPTY_STRING;

    static {
        wz5 wz5Var = new wz5();
        DEFAULT_INSTANCE = wz5Var;
        sm1.j(wz5.class, wz5Var);
    }

    public static w55 A() {
        return (w55) DEFAULT_INSTANCE.n();
    }

    public static void s(wz5 wz5Var, qp5 qp5Var) {
        wz5Var.getClass();
        wz5Var.level_ = qp5Var.a();
    }

    public static void t(wz5 wz5Var, String str) {
        wz5Var.getClass();
        wz5Var.tag_ = str;
    }

    public static void u(wz5 wz5Var, String str) {
        wz5Var.getClass();
        str.getClass();
        wz5Var.message_ = str;
    }

    public static wz5 w() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new wz5();
            case 2:
                return new w55();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ", new Object[]{"level_", "tag_", "message_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (wz5.class) {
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

    public final qp5 x() {
        qp5 qp5Var;
        int i = this.level_;
        if (i == 0) {
            qp5Var = qp5.UNSET;
        } else if (i == 1) {
            qp5Var = qp5.VERBOSE;
        } else if (i == 2) {
            qp5Var = qp5.DEBUG;
        } else if (i == 3) {
            qp5Var = qp5.INFO;
        } else if (i != 4) {
            qp5Var = i != 5 ? null : qp5.ERROR;
        } else {
            qp5Var = qp5.WARN;
        }
        return qp5Var == null ? qp5.UNRECOGNIZED : qp5Var;
    }

    public final String y() {
        return this.message_;
    }

    public final String z() {
        return this.tag_;
    }
}
