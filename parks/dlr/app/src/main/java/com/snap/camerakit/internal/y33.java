package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y33 extends sm1 {
    public static final int API_TOKEN_FIELD_NUMBER = 4;
    public static final int APPLICATION_ID_FIELD_NUMBER = 3;
    public static final int APP_VENDOR_ID_FIELD_NUMBER = 5;
    private static final y33 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int USER_AGENT_FIELD_NUMBER = 2;
    private String sessionId_ = Utils.Str.EMPTY_STRING;
    private String userAgent_ = Utils.Str.EMPTY_STRING;
    private String applicationId_ = Utils.Str.EMPTY_STRING;
    private String apiToken_ = Utils.Str.EMPTY_STRING;
    private String appVendorId_ = Utils.Str.EMPTY_STRING;

    static {
        y33 y33Var = new y33();
        DEFAULT_INSTANCE = y33Var;
        sm1.j(y33.class, y33Var);
    }

    public static zt2 C() {
        return (zt2) DEFAULT_INSTANCE.n();
    }

    public static void s(y33 y33Var, String str) {
        y33Var.getClass();
        y33Var.sessionId_ = str;
    }

    public static void t(y33 y33Var, String str) {
        y33Var.getClass();
        y33Var.userAgent_ = str;
    }

    public static void u(y33 y33Var, String str) {
        y33Var.getClass();
        str.getClass();
        y33Var.apiToken_ = str;
    }

    public static void v(y33 y33Var, String str) {
        y33Var.getClass();
        str.getClass();
        y33Var.appVendorId_ = str;
    }

    public static y33 z() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.sessionId_;
    }

    public final String B() {
        return this.userAgent_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new y33();
            case 2:
                return new zt2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"sessionId_", "userAgent_", "applicationId_", "apiToken_", "appVendorId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (y33.class) {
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
        return this.apiToken_;
    }

    public final String y() {
        return this.appVendorId_;
    }
}
