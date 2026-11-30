package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c51 extends sm1 {
    public static final int ASSET_ID_FIELD_NUMBER = 6;
    public static final int AUTOMATIC_DOWNLOAD_FIELD_NUMBER = 3;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final c51 DEFAULT_INSTANCE;
    public static final int DOWNLOAD_TIME_SEC_FIELD_NUMBER = 4;
    private static volatile cs0 PARSER = null;
    public static final int SIZE_BYTE_FIELD_NUMBER = 5;
    private String assetId_ = Utils.Str.EMPTY_STRING;
    private boolean automaticDownload_;
    private nz1 cameraKitEventBase_;
    private double downloadTimeSec_;
    private long sizeByte_;

    static {
        c51 c51Var = new c51();
        DEFAULT_INSTANCE = c51Var;
        sm1.j(c51.class, c51Var);
    }

    public static c51 B() {
        return DEFAULT_INSTANCE;
    }

    public static iv0 E() {
        return (iv0) DEFAULT_INSTANCE.n();
    }

    public static void s(c51 c51Var, double d) {
        c51Var.downloadTimeSec_ = d;
    }

    public static void t(c51 c51Var, long j) {
        c51Var.sizeByte_ = j;
    }

    public static void u(c51 c51Var, nz1 nz1Var) {
        c51Var.getClass();
        c51Var.cameraKitEventBase_ = nz1Var;
    }

    public static void v(c51 c51Var, String str) {
        c51Var.getClass();
        str.getClass();
        c51Var.assetId_ = str;
    }

    public static void w(c51 c51Var, boolean z) {
        c51Var.automaticDownload_ = z;
    }

    public final nz1 A() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }

    public final double C() {
        return this.downloadTimeSec_;
    }

    public final long D() {
        return this.sizeByte_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (uk0.a[lc1Var.ordinal()]) {
            case 1:
                return new c51();
            case 2:
                return new iv0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0006\u0005\u0000\u0000\u0000\u0001\t\u0003\u0007\u0004\u0000\u0005\u0003\u0006Ȉ", new Object[]{"cameraKitEventBase_", "automaticDownload_", "downloadTimeSec_", "sizeByte_", "assetId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (c51.class) {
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

    public final String y() {
        return this.assetId_;
    }

    public final boolean z() {
        return this.automaticDownload_;
    }
}
