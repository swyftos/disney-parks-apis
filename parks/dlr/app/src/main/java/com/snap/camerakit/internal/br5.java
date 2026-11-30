package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class br5 extends bd4 {
    public final View a;

    public br5(View view) {
        vc0.k(view, "view");
        this.a = view;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        vc0.k(ik3Var, "observer");
        if (v80.a(ik3Var)) {
            dh5 dh5Var = new dh5(this.a, ik3Var);
            ik3Var.c(dh5Var);
            this.a.addOnLayoutChangeListener(dh5Var);
        }
    }
}
