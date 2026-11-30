package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l6 extends sm1 {
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final l6 DEFAULT_INSTANCE;
    public static final int LENS_BAD_FRAMES_FIELD_NUMBER = 9;
    public static final int LENS_ENGINE_TIME_MS_FIELD_NUMBER = 7;
    public static final int LENS_FIRST_FRAME_MS_FIELD_NUMBER = 10;
    public static final int LENS_FPS_FIELD_NUMBER = 18;
    public static final int LENS_FPS_WARM_FIELD_NUMBER = 19;
    public static final int LENS_FRAME_TIME_MS_FIELD_NUMBER = 4;
    public static final int LENS_FRAME_TIME_WARM_MS_FIELD_NUMBER = 5;
    public static final int LENS_GPU_TIME_MS_FIELD_NUMBER = 16;
    public static final int LENS_GPU_TIME_WARM_MS_FIELD_NUMBER = 17;
    public static final int LENS_ID_FIELD_NUMBER = 2;
    public static final int LENS_LOAD_TIME_AND_FIVE_FRAMES_MS_FIELD_NUMBER = 20;
    public static final int LENS_LOAD_TIME_AND_TWENTY_FRAMES_MS_FIELD_NUMBER = 21;
    public static final int LENS_LOAD_TIME_MS_FIELD_NUMBER = 12;
    public static final int LENS_SCRIPT_TIME_MS_FIELD_NUMBER = 8;
    public static final int LENS_START_FRAME_RATIO_FIELD_NUMBER = 11;
    public static final int LENS_STD_FRAME_TIME_MS_FIELD_NUMBER = 14;
    public static final int LENS_STD_FRAME_TIME_WARM_MS_FIELD_NUMBER = 15;
    public static final int LENS_TRACKING_TIME_MS_FIELD_NUMBER = 6;
    public static final int LENS_UNLOAD_TIME_MS_FIELD_NUMBER = 13;
    private static volatile cs0 PARSER = null;
    public static final int WITH_RECORDING_OCCURING_FIELD_NUMBER = 3;
    private nz1 cameraKitEventBase_;
    private double lensBadFrames_;
    private double lensEngineTimeMs_;
    private double lensFirstFrameMs_;
    private double lensFpsWarm_;
    private double lensFps_;
    private double lensFrameTimeMs_;
    private double lensFrameTimeWarmMs_;
    private double lensGpuTimeMs_;
    private double lensGpuTimeWarmMs_;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private double lensLoadTimeAndFiveFramesMs_;
    private double lensLoadTimeAndTwentyFramesMs_;
    private double lensLoadTimeMs_;
    private double lensScriptTimeMs_;
    private double lensStartFrameRatio_;
    private double lensStdFrameTimeMs_;
    private double lensStdFrameTimeWarmMs_;
    private double lensTrackingTimeMs_;
    private double lensUnloadTimeMs_;
    private boolean withRecordingOccuring_;

    static {
        l6 l6Var = new l6();
        DEFAULT_INSTANCE = l6Var;
        sm1.j(l6.class, l6Var);
    }

    public static void A(l6 l6Var, String str) {
        l6Var.getClass();
        str.getClass();
        l6Var.lensId_ = str;
    }

    public static void B(l6 l6Var, boolean z) {
        l6Var.withRecordingOccuring_ = z;
    }

    public static void C(l6 l6Var, double d) {
        l6Var.lensTrackingTimeMs_ = d;
    }

    public static void D(l6 l6Var, double d) {
        l6Var.lensEngineTimeMs_ = d;
    }

    public static void E(l6 l6Var, double d) {
        l6Var.lensScriptTimeMs_ = d;
    }

    public static void F(l6 l6Var, double d) {
        l6Var.lensBadFrames_ = d;
    }

    public static void G(l6 l6Var, double d) {
        l6Var.lensFirstFrameMs_ = d;
    }

    public static void H(l6 l6Var, double d) {
        l6Var.lensStartFrameRatio_ = d;
    }

    public static void I(l6 l6Var, double d) {
        l6Var.lensLoadTimeMs_ = d;
    }

    public static void K(l6 l6Var, double d) {
        l6Var.lensUnloadTimeMs_ = d;
    }

    public static void M(l6 l6Var, double d) {
        l6Var.lensStdFrameTimeMs_ = d;
    }

    public static l6 N() {
        return DEFAULT_INSTANCE;
    }

    public static void O(l6 l6Var, double d) {
        l6Var.lensStdFrameTimeWarmMs_ = d;
    }

    public static void Q(l6 l6Var, double d) {
        l6Var.lensGpuTimeMs_ = d;
    }

    public static void S(l6 l6Var, double d) {
        l6Var.lensGpuTimeWarmMs_ = d;
    }

    public static void U(l6 l6Var, double d) {
        l6Var.lensFps_ = d;
    }

    public static void W(l6 l6Var, double d) {
        l6Var.lensFpsWarm_ = d;
    }

    public static void Y(l6 l6Var, double d) {
        l6Var.lensLoadTimeAndFiveFramesMs_ = d;
    }

    public static void a0(l6 l6Var, double d) {
        l6Var.lensLoadTimeAndTwentyFramesMs_ = d;
    }

    public static void c0(l6 l6Var, double d) {
        l6Var.lensFrameTimeMs_ = d;
    }

    public static t96 x() {
        return (t96) DEFAULT_INSTANCE.n();
    }

    public static void y(l6 l6Var, double d) {
        l6Var.lensFrameTimeWarmMs_ = d;
    }

    public static void z(l6 l6Var, nz1 nz1Var) {
        l6Var.getClass();
        l6Var.cameraKitEventBase_ = nz1Var;
    }

    public final nz1 L() {
        nz1 nz1Var = this.cameraKitEventBase_;
        return nz1Var == null ? nz1.F() : nz1Var;
    }

    public final double P() {
        return this.lensBadFrames_;
    }

    public final double R() {
        return this.lensEngineTimeMs_;
    }

    public final double T() {
        return this.lensFirstFrameMs_;
    }

    public final double V() {
        return this.lensFps_;
    }

    public final double X() {
        return this.lensFpsWarm_;
    }

    public final double Z() {
        return this.lensFrameTimeMs_;
    }

    public final double b0() {
        return this.lensFrameTimeWarmMs_;
    }

    public final double d0() {
        return this.lensGpuTimeMs_;
    }

    public final double e0() {
        return this.lensGpuTimeWarmMs_;
    }

    public final String f0() {
        return this.lensId_;
    }

    public final double g0() {
        return this.lensLoadTimeAndFiveFramesMs_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (b06.a[lc1Var.ordinal()]) {
            case 1:
                return new l6();
            case 2:
                return new t96();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0015\u0000\u0000\u0001\u0015\u0015\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\u0007\u0004\u0000\u0005\u0000\u0006\u0000\u0007\u0000\b\u0000\t\u0000\n\u0000\u000b\u0000\f\u0000\r\u0000\u000e\u0000\u000f\u0000\u0010\u0000\u0011\u0000\u0012\u0000\u0013\u0000\u0014\u0000\u0015\u0000", new Object[]{"cameraKitEventBase_", "lensId_", "withRecordingOccuring_", "lensFrameTimeMs_", "lensFrameTimeWarmMs_", "lensTrackingTimeMs_", "lensEngineTimeMs_", "lensScriptTimeMs_", "lensBadFrames_", "lensFirstFrameMs_", "lensStartFrameRatio_", "lensLoadTimeMs_", "lensUnloadTimeMs_", "lensStdFrameTimeMs_", "lensStdFrameTimeWarmMs_", "lensGpuTimeMs_", "lensGpuTimeWarmMs_", "lensFps_", "lensFpsWarm_", "lensLoadTimeAndFiveFramesMs_", "lensLoadTimeAndTwentyFramesMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (l6.class) {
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

    public final double h0() {
        return this.lensLoadTimeAndTwentyFramesMs_;
    }

    public final double i0() {
        return this.lensLoadTimeMs_;
    }

    public final double j0() {
        return this.lensScriptTimeMs_;
    }

    public final double k0() {
        return this.lensStartFrameRatio_;
    }

    public final double s() {
        return this.lensStdFrameTimeMs_;
    }

    public final double t() {
        return this.lensStdFrameTimeWarmMs_;
    }

    public final double u() {
        return this.lensTrackingTimeMs_;
    }

    public final double v() {
        return this.lensUnloadTimeMs_;
    }

    public final boolean w() {
        return this.withRecordingOccuring_;
    }
}
