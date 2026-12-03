package androidx.camera.camera2.internal.compat.quirk;

import java.util.Iterator;
import p112x.g0;
import p112x.k0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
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
