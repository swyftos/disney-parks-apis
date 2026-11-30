package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y94 extends sm1 {
    public static final int APPLY_DELAY_SEC_FIELD_NUMBER = 7;
    public static final int AVG_FPS_FIELD_NUMBER = 8;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final y94 DEFAULT_INSTANCE;
    public static final int IS_LENS_FIRST_WITHIN_DAY_FIELD_NUMBER = 9;
    public static final int IS_LENS_FIRST_WITHIN_MONTH_FIELD_NUMBER = 10;
    public static final int LENS_FRAME_PROCESSING_TIME_MS_AVG_FIELD_NUMBER = 3;
    public static final int LENS_FRAME_PROCESSING_TIME_MS_STD_FIELD_NUMBER = 4;
    public static final int LENS_GROUP_ID_FIELD_NUMBER = 11;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int RECORDING_TIME_SEC_FIELD_NUMBER = 6;
    public static final int VIEW_TIME_SEC_FIELD_NUMBER = 5;
    private double applyDelaySec_;
    private double avgFps_;
    private nz1 cameraKitEventBase_;
    private boolean isLensFirstWithinDay_;
    private boolean isLensFirstWithinMonth_;
    private double lensFrameProcessingTimeMsAvg_;
    private double lensFrameProcessingTimeMsStd_;
    private double recordingTimeSec_;
    private double viewTimeSec_;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String lensGroupId_ = Utils.Str.EMPTY_STRING;

    static {
        y94 y94Var = new y94();
        DEFAULT_INSTANCE = y94Var;
        sm1.j(y94.class, y94Var);
    }

    public static void A(y94 y94Var, double d) {
        y94Var.avgFps_ = d;
    }

    public static void B(y94 y94Var, double d) {
        y94Var.lensFrameProcessingTimeMsAvg_ = d;
    }

    public static void C(y94 y94Var, double d) {
        y94Var.lensFrameProcessingTimeMsStd_ = d;
    }

    public static y94 H() {
        return DEFAULT_INSTANCE;
    }

    public static hz3 Q() {
        return (hz3) DEFAULT_INSTANCE.n();
    }

    public static void s(y94 y94Var, double d) {
        y94Var.viewTimeSec_ = d;
    }

    public static void t(y94 y94Var, nz1 nz1Var) {
        y94Var.getClass();
        y94Var.cameraKitEventBase_ = nz1Var;
    }

    public static void u(y94 y94Var, String str) {
        y94Var.getClass();
        str.getClass();
        y94Var.lensGroupId_ = str;
    }

    public static void v(y94 y94Var, boolean z) {
        y94Var.isLensFirstWithinDay_ = z;
    }

    public static void w(y94 y94Var, double d) {
        y94Var.recordingTimeSec_ = d;
    }

    public static void x(y94 y94Var, String str) {
        y94Var.getClass();
        str.getClass();
        y94Var.lensId_ = str;
    }

    public static void y(y94 y94Var, boolean z) {
        y94Var.isLensFirstWithinMonth_ = z;
    }

    public static void z(y94 y94Var, double d) {
        y94Var.applyDelaySec_ = d;
    }

    public final double E() {
        return this.applyDelaySec_;
    }

    public final double F() {
        return this.avgFps_;
    }

    public final nz1 G() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }

    public final boolean I() {
        return this.isLensFirstWithinDay_;
    }

    public final boolean J() {
        return this.isLensFirstWithinMonth_;
    }

    public final double K() {
        return this.lensFrameProcessingTimeMsAvg_;
    }

    public final double L() {
        return this.lensFrameProcessingTimeMsStd_;
    }

    public final String M() {
        return this.lensGroupId_;
    }

    public final String N() {
        return this.lensId_;
    }

    public final double O() {
        return this.recordingTimeSec_;
    }

    public final double P() {
        return this.viewTimeSec_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (bp3.a[lc1Var.ordinal()]) {
            case 1:
                return new y94();
            case 2:
                return new hz3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\u0000\u0004\u0000\u0005\u0000\u0006\u0000\u0007\u0000\b\u0000\t\u0007\n\u0007\u000bȈ", new Object[]{"cameraKitEventBase_", "lensId_", "lensFrameProcessingTimeMsAvg_", "lensFrameProcessingTimeMsStd_", "viewTimeSec_", "recordingTimeSec_", "applyDelaySec_", "avgFps_", "isLensFirstWithinDay_", "isLensFirstWithinMonth_", "lensGroupId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (y94.class) {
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
}
