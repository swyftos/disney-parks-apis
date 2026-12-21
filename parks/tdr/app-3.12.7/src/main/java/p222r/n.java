package p222r;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import p300x.k0;

/* JADX INFO: compiled from: OverrideAeModeForStillCapture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f50921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f50922b = false;

    public n(k0 k0Var) {
        this.f50921a = k0Var.b(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void a() {
        this.f50922b = false;
    }

    public void b() {
        this.f50922b = true;
    }

    public boolean c(int i10) {
        return this.f50922b && i10 == 0 && this.f50921a;
    }
}
