package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ay3 extends sm1 {
    public static final int CONNECTIVITY_TYPE_FIELD_NUMBER = 4;
    private static final ay3 DEFAULT_INSTANCE;
    public static final int LOCALE_FIELD_NUMBER = 2;
    public static final int OS_TYPE_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private int connectivityType_;
    private int osType_;
    private String sessionId_ = Utils.Str.EMPTY_STRING;
    private String locale_ = Utils.Str.EMPTY_STRING;

    static {
        ay3 ay3Var = new ay3();
        DEFAULT_INSTANCE = ay3Var;
        sm1.j(ay3.class, ay3Var);
    }

    public static void s(ay3 ay3Var, y23 y23Var) {
        ay3Var.getClass();
        ay3Var.connectivityType_ = y23Var.a();
    }

    public static void t(ay3 ay3Var, wn3 wn3Var) {
        ay3Var.getClass();
        ay3Var.osType_ = wn3Var.a();
    }

    public static void u(ay3 ay3Var, String str) {
        ay3Var.getClass();
        str.getClass();
        ay3Var.sessionId_ = str;
    }

    public static void v(ay3 ay3Var, String str) {
        ay3Var.getClass();
        str.getClass();
        ay3Var.locale_ = str;
    }

    public static qi2 x() {
        return (qi2) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (s82.a[lc1Var.ordinal()]) {
            case 1:
                return new ay3();
            case 2:
                return new qi2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004\f", new Object[]{"sessionId_", "locale_", "osType_", "connectivityType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (ay3.class) {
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
