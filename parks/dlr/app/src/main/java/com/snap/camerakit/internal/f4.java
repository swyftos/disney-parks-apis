package com.snap.camerakit.internal;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f4 implements Runnable {
    public final /* synthetic */ ee a;

    public f4(ee eeVar) {
        this.a = eeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ee eeVar = this.a;
        LinkedHashSet linkedHashSet = eeVar.n.d.D;
        if (linkedHashSet != null) {
            linkedHashSet.remove(eeVar);
            if (this.a.n.d.D.isEmpty()) {
                wn1 wn1Var = this.a.n.d;
                wn1Var.b0.b(wn1Var.E, false);
                wn1 wn1Var2 = this.a.n.d;
                wn1Var2.D = null;
                if (wn1Var2.I.get()) {
                    this.a.n.d.H.a(wn1.f0);
                }
            }
        }
    }
}
