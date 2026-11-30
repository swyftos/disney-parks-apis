package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class da2 extends sm1 {
    public static final int BENCHMARK_NAME_FIELD_NUMBER = 2;
    public static final int BENCHMARK_VALUE_FIELD_NUMBER = 3;
    public static final int CAMERA_KIT_EVENT_BASE_FIELD_NUMBER = 1;
    private static final da2 DEFAULT_INSTANCE;
    private static volatile cs0 PARSER = null;
    public static final int PERFORMANCE_CLUSTER_FIELD_NUMBER = 4;
    public static final int WEBGL_RENDERER_INFO_FIELD_NUMBER = 5;
    private double benchmarkValue_;
    private nz1 cameraKitEventBase_;
    private long performanceCluster_;
    private String benchmarkName_ = Utils.Str.EMPTY_STRING;
    private String webglRendererInfo_ = Utils.Str.EMPTY_STRING;

    static {
        da2 da2Var = new da2();
        DEFAULT_INSTANCE = da2Var;
        sm1.j(da2.class, da2Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (bq1.a[lc1Var.ordinal()]) {
            case 1:
                return new da2();
            case 2:
                return new a02();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003\u0000\u0004\u0003\u0005Ȉ", new Object[]{"cameraKitEventBase_", "benchmarkName_", "benchmarkValue_", "performanceCluster_", "webglRendererInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (da2.class) {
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
