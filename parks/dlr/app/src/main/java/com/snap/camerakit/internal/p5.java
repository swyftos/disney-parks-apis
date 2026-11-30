package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p5 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final p5 DEFAULT_INSTANCE;
    public static final int LENS_ID_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER;
    private nz1 cameraKitEventBase_;
    private String name_ = Utils.Str.EMPTY_STRING;
    private String lensId_ = Utils.Str.EMPTY_STRING;

    static {
        p5 p5Var = new p5();
        DEFAULT_INSTANCE = p5Var;
        sm1.j(p5.class, p5Var);
    }

    public static y86 A() {
        return (y86) DEFAULT_INSTANCE.n();
    }

    public static void s(p5 p5Var, nz1 nz1Var) {
        p5Var.getClass();
        p5Var.cameraKitEventBase_ = nz1Var;
    }

    public static void t(p5 p5Var, String str) {
        p5Var.getClass();
        str.getClass();
        p5Var.name_ = str;
    }

    public static void u(p5 p5Var, String str) {
        p5Var.getClass();
        p5Var.lensId_ = str;
    }

    public static p5 x() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (gz5.a[lc1Var.ordinal()]) {
            case 1:
                return new p5();
            case 2:
                return new y86();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ", new Object[]{"cameraKitEventBase_", "name_", "lensId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (p5.class) {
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
