package p084r;

import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import p098u.O;
import p112x.k0;

/* JADX INFO: compiled from: UseFlashModeTorchFor3aUpdate.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TorchFlashRequiredFor3aUpdateQuirk f19626a;

    public A(k0 k0Var) {
        this.f19626a = (TorchFlashRequiredFor3aUpdateQuirk) k0Var.b(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    public boolean a() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = this.f19626a;
        boolean z4 = torchFlashRequiredFor3aUpdateQuirk != null && torchFlashRequiredFor3aUpdateQuirk.f();
        O.a("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z4);
        return z4;
    }
}
