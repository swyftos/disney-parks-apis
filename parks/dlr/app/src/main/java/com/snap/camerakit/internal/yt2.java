package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yt2 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final yt2 DEFAULT_INSTANCE;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int REASON_FIELD_NUMBER = 4;
    public static final int TYPE_FIELD_NUMBER = 3;
    private nz1 cameraKitEventBase_;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String type_ = Utils.Str.EMPTY_STRING;
    private String reason_ = Utils.Str.EMPTY_STRING;

    static {
        yt2 yt2Var = new yt2();
        DEFAULT_INSTANCE = yt2Var;
        sm1.j(yt2.class, yt2Var);
    }

    public static pj2 C() {
        return (pj2) DEFAULT_INSTANCE.n();
    }

    public static void s(yt2 yt2Var, nz1 nz1Var) {
        yt2Var.getClass();
        yt2Var.cameraKitEventBase_ = nz1Var;
    }

    public static void t(yt2 yt2Var, String str) {
        yt2Var.getClass();
        str.getClass();
        yt2Var.reason_ = str;
    }

    public static void u(yt2 yt2Var, String str) {
        yt2Var.getClass();
        str.getClass();
        yt2Var.lensId_ = str;
    }

    public static void v(yt2 yt2Var, String str) {
        yt2Var.getClass();
        yt2Var.type_ = str;
    }

    public static yt2 y() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.reason_;
    }

    public final String B() {
        return this.type_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (p92.a[lc1Var.ordinal()]) {
            case 1:
                return new yt2();
            case 2:
                return new pj2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"cameraKitEventBase_", "lensId_", "type_", "reason_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (yt2.class) {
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

    public final nz1 x() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }

    public final String z() {
        return this.lensId_;
    }
}
