package androidx.camera.camera2.internal.compat.quirk;

import java.util.Iterator;
import p300x.g0;
import p300x.k0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface CaptureIntentPreviewQuirk extends g0 {
    static boolean b(k0 k0Var) {
        Iterator it = k0Var.c(CaptureIntentPreviewQuirk.class).iterator();
        while (it.hasNext()) {
            if (((CaptureIntentPreviewQuirk) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    default boolean a() {
        return true;
    }
}
