package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class om0 extends wc4 implements p1, k41, j73 {
    public final mo2 d;

    public om0(nj1 nj1Var, mo2 mo2Var, yn4 yn4Var, jz4 jz4Var) {
        super(nj1Var, yn4Var, jz4Var);
        this.d = mo2Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        Object obj2 = get();
        d04 d04Var = d04.DISPOSED;
        if (obj2 != d04Var) {
            lazySet(d04Var);
            try {
                this.d.accept(obj);
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
        }
        nj1 nj1Var = (nj1) this.a.getAndSet(null);
        if (nj1Var != null) {
            nj1Var.b(this);
        }
    }
}
