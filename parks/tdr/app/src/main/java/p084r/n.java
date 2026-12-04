package p084r;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import p112x.k0;

/* JADX INFO: compiled from: OverrideAeModeForStillCapture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19644b = false;

    public n(k0 k0Var) {
        this.f19643a = k0Var.b(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void a() {
        this.f19644b = false;
    }

    public void b() {
        this.f19644b = true;
    }

    public boolean c(int i5) {
        return this.f19644b && i5 == 0 && this.f19643a;
    }
}
