package p084r;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p112x.k0;

/* JADX INFO: compiled from: TemplateParamsOverride.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19661b;

    public y(k0 k0Var) {
        this.f19660a = CaptureIntentPreviewQuirk.b(k0Var);
        this.f19661b = k0Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    public Map<CaptureRequest.Key<?>, Object> a(int i5) {
        if (i5 == 3 && this.f19660a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            return Collections.unmodifiableMap(map);
        }
        if (i5 != 4 || !this.f19661b) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap();
        map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        return Collections.unmodifiableMap(map2);
    }
}
