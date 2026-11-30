package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p61 extends wc4 implements ik3 {
    public final mo2 d;

    public p61(nj1 nj1Var, mo2 mo2Var) {
        super(nj1Var, null, oi4.c);
        this.d = mo2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (get() != d04.DISPOSED) {
            try {
                this.d.accept(obj);
            } catch (Throwable th) {
                lc4.a(th);
                ((gc0) get()).c();
                a(th);
            }
        }
    }
}
