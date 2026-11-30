package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gz1 extends sm1 {
    public static final int ASSET_ID_FIELD_NUMBER = 3;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final gz1 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER;
    private String assetId_ = Utils.Str.EMPTY_STRING;
    private nz1 cameraKitEventBase_;

    static {
        gz1 gz1Var = new gz1();
        DEFAULT_INSTANCE = gz1Var;
        sm1.j(gz1.class, gz1Var);
    }

    public static void s(gz1 gz1Var, nz1 nz1Var) {
        gz1Var.getClass();
        gz1Var.cameraKitEventBase_ = nz1Var;
    }

    public static void t(gz1 gz1Var, String str) {
        gz1Var.getClass();
        str.getClass();
        gz1Var.assetId_ = str;
    }

    public static gz1 x() {
        return DEFAULT_INSTANCE;
    }

    public static ip1 y() {
        return (ip1) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (cf1.a[lc1Var.ordinal()]) {
            case 1:
                return new gz1();
            case 2:
                return new ip1();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\t\u0003Ȉ", new Object[]{"cameraKitEventBase_", "assetId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (gz1.class) {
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

    public final String v() {
        return this.assetId_;
    }

    public final nz1 w() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }
}
