package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fe3 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final fe3 DEFAULT_INSTANCE;
    public static final int LENS_GROUP_ID_FIELD_NUMBER = 4;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int VIEW_TIME_SEC_FIELD_NUMBER = 3;
    private nz1 cameraKitEventBase_;
    private double viewTimeSec_;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String lensGroupId_ = Utils.Str.EMPTY_STRING;

    static {
        fe3 fe3Var = new fe3();
        DEFAULT_INSTANCE = fe3Var;
        sm1.j(fe3.class, fe3Var);
    }

    public static d43 C() {
        return (d43) DEFAULT_INSTANCE.n();
    }

    public static void s(fe3 fe3Var, double d) {
        fe3Var.viewTimeSec_ = d;
    }

    public static void t(fe3 fe3Var, nz1 nz1Var) {
        fe3Var.getClass();
        fe3Var.cameraKitEventBase_ = nz1Var;
    }

    public static void u(fe3 fe3Var, String str) {
        fe3Var.getClass();
        str.getClass();
        fe3Var.lensId_ = str;
    }

    public static void v(fe3 fe3Var, String str) {
        fe3Var.getClass();
        str.getClass();
        fe3Var.lensGroupId_ = str;
    }

    public static fe3 y() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.lensId_;
    }

    public final double B() {
        return this.viewTimeSec_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (eu2.a[lc1Var.ordinal()]) {
            case 1:
                return new fe3();
            case 2:
                return new d43();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\u0000\u0004Ȉ", new Object[]{"cameraKitEventBase_", "lensId_", "viewTimeSec_", "lensGroupId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (fe3.class) {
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
        return this.lensGroupId_;
    }
}
