package dg0;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class v3 extends i5 {
    public static final CameraCharacteristics.Key a;
    public static final CameraCharacteristics.Key b;

    static {
        b0.b("samsung.android.control.meteringAvailableMode", int[].class);
        a = b0.b("samsung.android.control.pafAvailableMode", Boolean.TYPE);
        b = b0.b("samsung.android.lens.info.availableOpticalStabilizationOperationMode", int[].class);
    }
}
