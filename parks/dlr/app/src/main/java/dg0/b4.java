package dg0;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes8.dex */
public final class b4 implements Camera.AutoFocusCallback {
    public final /* synthetic */ q0 a;

    public b4(q0 q0Var) {
        this.a = q0Var;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        com.microblink.blinkcard.util.b.k(this.a, "Full autofocus cycle completed with success: {}", Boolean.valueOf(z));
        q0 q0Var = this.a;
        q0Var.e = false;
        q0Var.c = false;
        q4 q4Var = q0Var.g;
        if (q4Var != null) {
            v5 v5VarA = q4Var.a();
            if (v5VarA == null ? false : q4Var.h(v5VarA.j)) {
                com.microblink.blinkcard.util.b.g(this.a, "This is a device with untrusty focus. We will assume that focus has succeeded!", new Object[0]);
                z = true;
            }
        }
        q0 q0Var2 = this.a;
        lf0.b bVar = q0Var2.b;
        if (bVar != null) {
            bVar.f(q0Var2.d);
            q0 q0Var3 = this.a;
            q0Var3.f = z;
            if (!z) {
                q0Var3.b.a();
            }
        }
        if (this.a.a != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                parameters.setFocusMode("continuous-picture");
                camera.setParameters(parameters);
            } catch (RuntimeException e) {
                com.microblink.blinkcard.util.b.m(this.a, e, "Failed to transfer camera back into continuous autofocus mode! This is a device issue!", new Object[0]);
            }
        }
    }
}
