package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class up1 extends sm1 {
    public static final int AUTOMATIC_DOWNLOAD_FIELD_NUMBER = 3;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final up1 DEFAULT_INSTANCE;
    public static final int DOWNLOAD_TIME_SEC_FIELD_NUMBER = 4;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int SIZE_BYTE_FIELD_NUMBER = 5;
    private boolean automaticDownload_;
    private nz1 cameraKitEventBase_;
    private double downloadTimeSec_;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private long sizeByte_;

    static {
        up1 up1Var = new up1();
        DEFAULT_INSTANCE = up1Var;
        sm1.j(up1.class, up1Var);
    }

    public static up1 A() {
        return DEFAULT_INSTANCE;
    }

    public static rf1 E() {
        return (rf1) DEFAULT_INSTANCE.n();
    }

    public static void s(up1 up1Var, double d) {
        up1Var.downloadTimeSec_ = d;
    }

    public static void t(up1 up1Var, long j) {
        up1Var.sizeByte_ = j;
    }

    public static void u(up1 up1Var, nz1 nz1Var) {
        up1Var.getClass();
        up1Var.cameraKitEventBase_ = nz1Var;
    }

    public static void v(up1 up1Var, String str) {
        up1Var.getClass();
        str.getClass();
        up1Var.lensId_ = str;
    }

    public static void w(up1 up1Var, boolean z) {
        up1Var.automaticDownload_ = z;
    }

    public final double B() {
        return this.downloadTimeSec_;
    }

    public final String C() {
        return this.lensId_;
    }

    public final long D() {
        return this.sizeByte_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (p51.a[lc1Var.ordinal()]) {
            case 1:
                return new up1();
            case 2:
                return new rf1();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\u0007\u0004\u0000\u0005\u0003", new Object[]{"cameraKitEventBase_", "lensId_", "automaticDownload_", "downloadTimeSec_", "sizeByte_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (up1.class) {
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

    public final boolean y() {
        return this.automaticDownload_;
    }

    public final nz1 z() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }
}
