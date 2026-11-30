package xg0;

import android.hardware.Camera;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class a4 implements Camera.AutoFocusCallback {
    public final /* synthetic */ q0 a;

    public a4(q0 q0Var) {
        this.a = q0Var;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        zg0.e.k(this.a, "Full autofocus cycle completed with success: {}", Boolean.valueOf(z));
        q0 q0Var = this.a;
        q0Var.e = false;
        q0Var.c = false;
        p4 p4Var = q0Var.g;
        if (p4Var != null) {
            u5 u5VarA = p4Var.a();
            if (u5VarA == null ? false : p4Var.h(u5VarA.j)) {
                zg0.e.g(this.a, "This is a device with untrusty focus. We will assume that focus has succeeded!", new Object[0]);
                z = true;
            }
        }
        q0 q0Var2 = this.a;
        fg0.b bVar = q0Var2.b;
        if (bVar != null) {
            bVar.e(q0Var2.d);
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
                zg0.e.m(this.a, e, "Failed to transfer camera back into continuous autofocus mode! This is a device issue!", new Object[0]);
            }
        }
    }
}
