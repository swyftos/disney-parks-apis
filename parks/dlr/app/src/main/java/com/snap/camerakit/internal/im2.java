package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class im2 extends sm1 {
    public static final int API_TOKEN_FIELD_NUMBER = 1;
    public static final int APPLICATION_ID_FIELD_NUMBER = 3;
    private static final im2 DEFAULT_INSTANCE;
    public static final int IS_ROOTED_FIELD_NUMBER = 5;
    private static volatile cs0 PARSER = null;
    public static final int PROCESS_NAME_FIELD_NUMBER = 4;
    public static final int USER_AGENT_FIELD_NUMBER = 2;
    private boolean isRooted_;
    private String apiToken_ = Utils.Str.EMPTY_STRING;
    private String userAgent_ = Utils.Str.EMPTY_STRING;
    private String applicationId_ = Utils.Str.EMPTY_STRING;
    private String processName_ = Utils.Str.EMPTY_STRING;

    static {
        im2 im2Var = new im2();
        DEFAULT_INSTANCE = im2Var;
        sm1.j(im2.class, im2Var);
    }

    public static void s(im2 im2Var, String str) {
        im2Var.getClass();
        str.getClass();
        im2Var.apiToken_ = str;
    }

    public static void t(im2 im2Var, boolean z) {
        im2Var.isRooted_ = z;
    }

    public static void u(im2 im2Var, String str) {
        im2Var.getClass();
        str.getClass();
        im2Var.processName_ = str;
    }

    public static void v(im2 im2Var, String str) {
        im2Var.getClass();
        str.getClass();
        im2Var.userAgent_ = str;
    }

    public static void w(im2 im2Var, String str) {
        im2Var.getClass();
        str.getClass();
        im2Var.applicationId_ = str;
    }

    public static dc2 y() {
        return (dc2) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (f22.a[lc1Var.ordinal()]) {
            case 1:
                return new im2();
            case 2:
                return new dc2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0007", new Object[]{"apiToken_", "userAgent_", "applicationId_", "processName_", "isRooted_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (im2.class) {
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
