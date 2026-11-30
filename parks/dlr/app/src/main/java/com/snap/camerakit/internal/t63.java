package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t63 implements pq2, gc0 {
    public final ms1 a;
    public final nj1 b = new nj1();

    public t63(ms1 ms1Var) {
        this.a = ms1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vo4 vo4Var = (vo4) obj;
        vc0.j(vo4Var, "action");
        return new zw2(this, vo4Var, this.b);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.b;
    }
}
