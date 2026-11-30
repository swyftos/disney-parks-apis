package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e75 extends bd4 {
    public final View a;
    public final boolean b;

    public e75(View view, boolean z) {
        vc0.k(view, "view");
        this.a = view;
        this.b = z;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        vc0.k(ik3Var, "observer");
        if (v80.a(ik3Var)) {
            dx4 dx4Var = new dx4(this.a, this.b, ik3Var);
            ik3Var.c(dx4Var);
            this.a.addOnAttachStateChangeListener(dx4Var);
        }
    }
}
