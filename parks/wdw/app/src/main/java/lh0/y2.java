package lh0;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes3.dex */
public final class y2 implements Camera.AutoFocusMoveCallback {
    public final /* synthetic */ q0 a;

    public y2(q0 q0Var) {
        this.a = q0Var;
    }

    @Override // android.hardware.Camera.AutoFocusMoveCallback
    public final void onAutoFocusMoving(boolean z, Camera camera) {
        com.microblink.blinkcard.util.b.a(this.a, "Autofocus move callback start: {}", Boolean.valueOf(z));
        q0 q0Var = this.a;
        q0Var.c = z;
        tg0.b bVar = q0Var.b;
        if (bVar != null) {
            if (z) {
                bVar.b(q0Var.d);
                this.a.f = false;
            } else {
                bVar.g(q0Var.d);
                this.a.f = true;
            }
        }
    }
}
