package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pv2 extends bd4 {
    public final View a;

    public pv2(View view) {
        vc0.k(view, "view");
        this.a = view;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        vc0.k(ik3Var, "observer");
        if (v80.a(ik3Var)) {
            gl2 gl2Var = new gl2(this.a, ik3Var);
            ik3Var.c(gl2Var);
            this.a.getViewTreeObserver().addOnGlobalLayoutListener(gl2Var);
        }
    }
}
