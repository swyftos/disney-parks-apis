package p084r;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import p112x.k0;

/* JADX INFO: renamed from: r.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoFlashAEModeDisabler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1379b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19630b;

    public C1379b(k0 k0Var) {
        this.f19629a = k0Var.a(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f19630b = b.b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    public int a(int i5) {
        if ((this.f19629a || this.f19630b) && i5 == 2) {
            return 1;
        }
        return i5;
    }
}
