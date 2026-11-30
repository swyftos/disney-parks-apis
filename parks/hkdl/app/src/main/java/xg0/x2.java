package xg0;

import android.hardware.Camera;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class x2 implements Camera.AutoFocusMoveCallback {
    public final /* synthetic */ q0 a;

    public x2(q0 q0Var) {
        this.a = q0Var;
    }

    @Override // android.hardware.Camera.AutoFocusMoveCallback
    public final void onAutoFocusMoving(boolean z, Camera camera) {
        zg0.e.a(this.a, "Autofocus move callback start: {}", Boolean.valueOf(z));
        q0 q0Var = this.a;
        q0Var.c = z;
        fg0.b bVar = q0Var.b;
        if (bVar != null) {
            if (z) {
                bVar.b(q0Var.d);
                this.a.f = false;
            } else {
                bVar.e(q0Var.d);
                this.a.f = true;
            }
        }
    }
}
