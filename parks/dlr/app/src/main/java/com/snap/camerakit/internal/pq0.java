package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pq0 extends ae2 {
    public final Object[] b;

    public pq0(Object[] objArr) {
        this.b = objArr;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        if (ku3Var instanceof o91) {
            ku3Var.d(new vv((o91) ku3Var, this.b));
        } else {
            ku3Var.d(new e60(ku3Var, this.b));
        }
    }
}
