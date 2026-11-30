package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aw0 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final aw0 DEFAULT_INSTANCE;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER;
    private nz1 cameraKitEventBase_;
    private String lensId_ = Utils.Str.EMPTY_STRING;

    static {
        aw0 aw0Var = new aw0();
        DEFAULT_INSTANCE = aw0Var;
        sm1.j(aw0.class, aw0Var);
    }

    public static void s(aw0 aw0Var, nz1 nz1Var) {
        aw0Var.getClass();
        aw0Var.cameraKitEventBase_ = nz1Var;
    }

    public static void t(aw0 aw0Var, String str) {
        aw0Var.getClass();
        str.getClass();
        aw0Var.lensId_ = str;
    }

    public static aw0 w() {
        return DEFAULT_INSTANCE;
    }

    public static hl0 y() {
        return (hl0) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (jb0.a[lc1Var.ordinal()]) {
            case 1:
                return new aw0();
            case 2:
                return new hl0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002Ȉ", new Object[]{"cameraKitEventBase_", "lensId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (aw0.class) {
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

    public final nz1 v() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }

    public final String x() {
        return this.lensId_;
    }
}
