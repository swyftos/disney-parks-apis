package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fv4 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final fv4 DEFAULT_INSTANCE;
    public static final int LENS_ID_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER;
    private nz1 cameraKitEventBase_;
    private String name_ = Utils.Str.EMPTY_STRING;
    private String lensId_ = Utils.Str.EMPTY_STRING;

    static {
        fv4 fv4Var = new fv4();
        DEFAULT_INSTANCE = fv4Var;
        sm1.j(fv4.class, fv4Var);
    }

    public static jl4 A() {
        return (jl4) DEFAULT_INSTANCE.n();
    }

    public static void s(fv4 fv4Var, nz1 nz1Var) {
        fv4Var.getClass();
        fv4Var.cameraKitEventBase_ = nz1Var;
    }

    public static void t(fv4 fv4Var, String str) {
        fv4Var.getClass();
        str.getClass();
        fv4Var.name_ = str;
    }

    public static void u(fv4 fv4Var, String str) {
        fv4Var.getClass();
        fv4Var.lensId_ = str;
    }

    public static fv4 x() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (d94.a[lc1Var.ordinal()]) {
            case 1:
                return new fv4();
            case 2:
                return new jl4();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ", new Object[]{"cameraKitEventBase_", "name_", "lensId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (fv4.class) {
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
        return this.name_;
    }
}
