package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class y0 extends hq4 {
    public y0(ku3 ku3Var) {
        super(ku3Var);
    }

    @Override // com.snap.camerakit.internal.p75
    public final void a(Object obj) {
        if (g()) {
            return;
        }
        if (obj == null) {
            d(z14.a("onNext called with a null value."));
        } else if (get() == 0) {
            j();
        } else {
            this.a.a(obj);
            vl3.d(this, 1L);
        }
    }

    public abstract void j();
}
