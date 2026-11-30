package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k43 extends sm1 {
    public static final int APPLY_DELAY_SEC_FIELD_NUMBER = 9;
    public static final int AVG_FPS_FIELD_NUMBER = 10;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final k43 DEFAULT_INSTANCE;
    public static final int IS_LENS_FIRST_WITHIN_DAY_FIELD_NUMBER = 11;
    public static final int IS_LENS_FIRST_WITHIN_MONTH_FIELD_NUMBER = 12;
    public static final int LENS_FRAME_PROCESSING_TIME_MS_AVG_FIELD_NUMBER = 5;
    public static final int LENS_FRAME_PROCESSING_TIME_MS_STD_FIELD_NUMBER = 6;
    public static final int LENS_GROUP_ID_FIELD_NUMBER = 13;
    public static final int LENS_ID_FIELD_NUMBER = 4;
    private static volatile cs0 PARSER = null;
    public static final int PERFORMANCE_CLUSTER_FIELD_NUMBER = 2;
    public static final int RECORDING_TIME_SEC_FIELD_NUMBER = 8;
    public static final int VIEW_TIME_SEC_FIELD_NUMBER = 7;
    public static final int WEBGL_RENDERER_INFO_FIELD_NUMBER = 3;
    private double applyDelaySec_;
    private double avgFps_;
    private nz1 cameraKitEventBase_;
    private boolean isLensFirstWithinDay_;
    private boolean isLensFirstWithinMonth_;
    private double lensFrameProcessingTimeMsAvg_;
    private double lensFrameProcessingTimeMsStd_;
    private long performanceCluster_;
    private double recordingTimeSec_;
    private double viewTimeSec_;
    private String webglRendererInfo_ = Utils.Str.EMPTY_STRING;
    private String lensId_ = Utils.Str.EMPTY_STRING;
    private String lensGroupId_ = Utils.Str.EMPTY_STRING;

    static {
        k43 k43Var = new k43();
        DEFAULT_INSTANCE = k43Var;
        sm1.j(k43.class, k43Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ck2.a[lc1Var.ordinal()]) {
            case 1:
                return new k43();
            case 2:
                return new lu2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\r\u0000\u0000\u0001\r\r\u0000\u0000\u0000\u0001\t\u0002\u0003\u0003Ȉ\u0004Ȉ\u0005\u0000\u0006\u0000\u0007\u0000\b\u0000\t\u0000\n\u0000\u000b\u0007\f\u0007\rȈ", new Object[]{"cameraKitEventBase_", "performanceCluster_", "webglRendererInfo_", "lensId_", "lensFrameProcessingTimeMsAvg_", "lensFrameProcessingTimeMsStd_", "viewTimeSec_", "recordingTimeSec_", "applyDelaySec_", "avgFps_", "isLensFirstWithinDay_", "isLensFirstWithinMonth_", "lensGroupId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (k43.class) {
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
