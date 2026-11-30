package com.snap.camerakit.internal;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gl2 extends pj4 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final View b;
    public final ik3 c;

    public gl2(View view, ik3 ik3Var) {
        vc0.k(view, "view");
        vc0.k(ik3Var, "observer");
        this.b = view;
        this.c = ik3Var;
    }

    @Override // com.snap.camerakit.internal.pj4
    public final void a() {
        this.b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.a.get()) {
            return;
        }
        this.c.a(u92.a);
    }
}
