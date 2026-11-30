package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ww0 extends k24 implements ik3 {
    public final mo2 d;

    public ww0(mo2 mo2Var, og1 og1Var) {
        super(og1Var);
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
