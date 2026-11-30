package com.snap.camerakit.internal;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ux5 implements Runnable {
    public final /* synthetic */ ee a;
    public final /* synthetic */ lo b;

    public ux5(lo loVar, ee eeVar) {
        this.b = loVar;
        this.a = eeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.a.get() != wn1.i0) {
            this.a.i();
            return;
        }
        wn1 wn1Var = this.b.d;
        if (wn1Var.D == null) {
            wn1Var.D = new LinkedHashSet();
            wn1 wn1Var2 = this.b.d;
            wn1Var2.b0.b(wn1Var2.E, true);
        }
        this.b.d.D.add(this.a);
    }
}
