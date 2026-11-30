package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ap5 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final ap5 DEFAULT_INSTANCE;
    public static final int LENS_ID_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int PROPERTY_KEY_FIELD_NUMBER = 4;
    public static final int PROPERTY_VALUE_FIELD_NUMBER = 5;
    private nz1 cameraKitEventBase_;
    private String name_ = Utils.Str.EMPTY_STRING;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String propertyKey_ = Utils.Str.EMPTY_STRING;
    private String propertyValue_ = Utils.Str.EMPTY_STRING;

    static {
        ap5 ap5Var = new ap5();
        DEFAULT_INSTANCE = ap5Var;
        sm1.j(ap5.class, ap5Var);
    }

    public static df5 E() {
        return (df5) DEFAULT_INSTANCE.n();
    }

    public static void s(ap5 ap5Var, nz1 nz1Var) {
        ap5Var.getClass();
        ap5Var.cameraKitEventBase_ = nz1Var;
    }

    public static void t(ap5 ap5Var, String str) {
        ap5Var.getClass();
        str.getClass();
        ap5Var.propertyKey_ = str;
    }

    public static void u(ap5 ap5Var, String str) {
        ap5Var.getClass();
        str.getClass();
        ap5Var.propertyValue_ = str;
    }

    public static void v(ap5 ap5Var, String str) {
        ap5Var.getClass();
        str.getClass();
        ap5Var.name_ = str;
    }

    public static void w(ap5 ap5Var, String str) {
        ap5Var.getClass();
        ap5Var.lensId_ = str;
    }

    public static ap5 z() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.lensId_;
    }

    public final String B() {
        return this.name_;
    }

    public final String C() {
        return this.propertyKey_;
    }

    public final String D() {
        return this.propertyValue_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (g55.a[lc1Var.ordinal()]) {
            case 1:
                return new ap5();
            case 2:
                return new df5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"cameraKitEventBase_", "name_", "lensId_", "propertyKey_", "propertyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (ap5.class) {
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

    public final nz1 y() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }
}
