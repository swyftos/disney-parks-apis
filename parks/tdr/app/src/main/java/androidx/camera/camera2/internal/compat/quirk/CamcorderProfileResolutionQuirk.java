package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import java.util.List;
import p070o.k;
import p070o.v;
import p112x.g0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class CamcorderProfileResolutionQuirk implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f7274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Size> f7275b = null;

    public CamcorderProfileResolutionQuirk(k kVar) {
        this.f7274a = kVar.b();
    }

    static boolean c(k kVar) {
        Integer num = (Integer) kVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
