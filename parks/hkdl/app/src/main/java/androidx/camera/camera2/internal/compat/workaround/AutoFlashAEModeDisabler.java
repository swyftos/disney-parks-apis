package androidx.camera.camera2.internal.compat.workaround;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.DeviceQuirks;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class AutoFlashAEModeDisabler {
    public int getCorrectedAeMode(int i6) {
        if (((CrashWhenTakingPhotoWithAutoFlashAEModeQuirk) DeviceQuirks.get(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class)) == null || i6 != 2) {
            return i6;
        }
        return 1;
    }
}
