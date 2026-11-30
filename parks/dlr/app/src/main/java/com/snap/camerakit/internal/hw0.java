package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hw0 extends sm1 {
    public static final int CAMERA_FIELD_NUMBER = 3;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final hw0 DEFAULT_INSTANCE;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    public static final int MEDIA_TYPE_FIELD_NUMBER = 4;
    private static volatile cs0 PARSER = null;
    public static final int RECORDING_TIME_SEC_FIELD_NUMBER = 5;
    private nz1 cameraKitEventBase_;
    private int camera_;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private int mediaType_;
    private double recordingTimeSec_;

    static {
        hw0 hw0Var = new hw0();
        DEFAULT_INSTANCE = hw0Var;
        sm1.j(hw0.class, hw0Var);
    }

    public static hw0 A() {
        return DEFAULT_INSTANCE;
    }

    public static pl0 E() {
        return (pl0) DEFAULT_INSTANCE.n();
    }

    public static void s(hw0 hw0Var, double d) {
        hw0Var.recordingTimeSec_ = d;
    }

    public static void t(hw0 hw0Var, nz1 nz1Var) {
        hw0Var.getClass();
        hw0Var.cameraKitEventBase_ = nz1Var;
    }

    public static void u(hw0 hw0Var, rt2 rt2Var) {
        hw0Var.getClass();
        hw0Var.camera_ = rt2Var.a();
    }

    public static void v(hw0 hw0Var, aw4 aw4Var) {
        hw0Var.getClass();
        hw0Var.mediaType_ = aw4Var.a();
    }

    public static void w(hw0 hw0Var, String str) {
        hw0Var.getClass();
        hw0Var.lensId_ = str;
    }

    public final String B() {
        return this.lensId_;
    }

    public final aw4 C() {
        aw4 aw4Var;
        int i = this.mediaType_;
        if (i == 0) {
            aw4Var = aw4.CAMERA_KIT_MEDIA_TYPE_UNKNOWN;
        } else if (i != 1) {
            aw4Var = i != 2 ? null : aw4.CAMERA_KIT_MEDIA_TYPE_VIDEO;
        } else {
            aw4Var = aw4.CAMERA_KIT_MEDIA_TYPE_IMAGE;
        }
        return aw4Var == null ? aw4.UNRECOGNIZED : aw4Var;
    }

    public final double D() {
        return this.recordingTimeSec_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qb0.a[lc1Var.ordinal()]) {
            case 1:
                return new hw0();
            case 2:
                return new pl0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\f\u0004\f\u0005\u0000", new Object[]{"cameraKitEventBase_", "lensId_", "camera_", "mediaType_", "recordingTimeSec_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (hw0.class) {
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

    public final rt2 y() {
        rt2 rt2Var;
        int i = this.camera_;
        if (i == 0) {
            rt2Var = rt2.CAMERA_KIT_CAMERA_TYPE_UNKNOWN;
        } else if (i != 1) {
            rt2Var = i != 2 ? null : rt2.CAMERA_KIT_CAMERA_TYPE_BACK;
        } else {
            rt2Var = rt2.CAMERA_KIT_CAMERA_TYPE_FRONT;
        }
        return rt2Var == null ? rt2.UNRECOGNIZED : rt2Var;
    }

    public final nz1 z() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }
}
