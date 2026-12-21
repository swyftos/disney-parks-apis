package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import java.util.List;
import p183o.k;
import p183o.v;
import p300x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class CamcorderProfileResolutionQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f16626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Size> f16627b = null;

    public CamcorderProfileResolutionQuirk(k kVar) {
        this.f16626a = kVar.b();
    }

    static boolean c(k kVar) {
        Integer num = (Integer) kVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
