package xg0;

import android.hardware.camera2.CaptureRequest;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class x extends h5 {
    public static final CaptureRequest.Key a;
    public static final CaptureRequest.Key b;

    static {
        Class cls = Integer.TYPE;
        b0.a("samsung.android.control.meteringMode", cls);
        a = b0.a("samsung.android.control.pafMode", cls);
        b = b0.a("samsung.android.lens.opticalStabilizationOperationMode", cls);
    }
}
