package p222r;

import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import p261u.O;
import p300x.k0;

/* JADX INFO: compiled from: UseFlashModeTorchFor3aUpdate.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TorchFlashRequiredFor3aUpdateQuirk f50904a;

    public A(k0 k0Var) {
        this.f50904a = (TorchFlashRequiredFor3aUpdateQuirk) k0Var.b(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    public boolean a() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = this.f50904a;
        boolean z10 = torchFlashRequiredFor3aUpdateQuirk != null && torchFlashRequiredFor3aUpdateQuirk.f();
        O.a("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z10);
        return z10;
    }
}
