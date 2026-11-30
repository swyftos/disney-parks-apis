package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vp5 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final vp5 DEFAULT_INSTANCE;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int UPCOMING_LENS_ID_FIELD_NUMBER = 3;
    private nz1 cameraKitEventBase_;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String upcomingLensId_ = Utils.Str.EMPTY_STRING;

    static {
        vp5 vp5Var = new vp5();
        DEFAULT_INSTANCE = vp5Var;
        sm1.j(vp5.class, vp5Var);
    }

    public static yf5 A() {
        return (yf5) DEFAULT_INSTANCE.n();
    }

    public static void s(vp5 vp5Var, nz1 nz1Var) {
        vp5Var.getClass();
        vp5Var.cameraKitEventBase_ = nz1Var;
    }

    public static void t(vp5 vp5Var, String str) {
        vp5Var.getClass();
        vp5Var.lensId_ = str;
    }

    public static void u(vp5 vp5Var, String str) {
        vp5Var.getClass();
        vp5Var.upcomingLensId_ = str;
    }

    public static vp5 x() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (b65.a[lc1Var.ordinal()]) {
            case 1:
                return new vp5();
            case 2:
                return new yf5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ", new Object[]{"cameraKitEventBase_", "lensId_", "upcomingLensId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (vp5.class) {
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

    public final nz1 w() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }

    public final String y() {
        return this.lensId_;
    }

    public final String z() {
        return this.upcomingLensId_;
    }
}
