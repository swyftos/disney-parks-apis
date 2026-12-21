package p222r;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: StillCaptureFlow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f50934a;

    public v() {
        this.f50934a = ((StillCaptureFlashStopRepeatingQuirk) b.b(StillCaptureFlashStopRepeatingQuirk.class)) != null;
    }

    public boolean a(List<CaptureRequest> list, boolean z10) {
        if (this.f50934a && z10) {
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
