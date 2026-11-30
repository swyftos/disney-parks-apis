package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dx4 extends pj4 implements View.OnAttachStateChangeListener {
    public final View b;
    public final boolean c;
    public final ik3 d;

    public dx4(View view, boolean z, ik3 ik3Var) {
        vc0.k(view, "view");
        vc0.k(ik3Var, "observer");
        this.b = view;
        this.c = z;
        this.d = ik3Var;
    }

    @Override // com.snap.camerakit.internal.pj4
    public final void a() {
        this.b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        vc0.k(view, "v");
        if (!this.c || this.a.get()) {
            return;
        }
        this.d.a(u92.a);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        vc0.k(view, "v");
        if (this.c || this.a.get()) {
            return;
        }
        this.d.a(u92.a);
    }
}
