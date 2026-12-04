package p084r;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: StillCaptureFlow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19656a;

    public v() {
        this.f19656a = ((StillCaptureFlashStopRepeatingQuirk) b.b(StillCaptureFlashStopRepeatingQuirk.class)) != null;
    }

    public boolean a(List<CaptureRequest> list, boolean z4) {
        if (this.f19656a && z4) {
            Iterator<CaptureRequest> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next().get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
