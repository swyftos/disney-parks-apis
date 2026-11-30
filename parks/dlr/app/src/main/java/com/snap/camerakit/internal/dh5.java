package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dh5 extends pj4 implements View.OnLayoutChangeListener {
    public final View b;
    public final ik3 c;

    public dh5(View view, ik3 ik3Var) {
        vc0.k(view, "view");
        vc0.k(ik3Var, "observer");
        this.b = view;
        this.c = ik3Var;
    }

    @Override // com.snap.camerakit.internal.pj4
    public final void a() {
        this.b.removeOnLayoutChangeListener(this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        vc0.k(view, "v");
        if (this.a.get()) {
            return;
        }
        this.c.a(u92.a);
    }
}
