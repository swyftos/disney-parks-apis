package p222r;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import p300x.k0;

/* JADX INFO: renamed from: r.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoFlashAEModeDisabler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C4869b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f50907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f50908b;

    public C4869b(k0 k0Var) {
        this.f50907a = k0Var.a(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f50908b = b.b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    public int a(int i10) {
        if ((this.f50907a || this.f50908b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
