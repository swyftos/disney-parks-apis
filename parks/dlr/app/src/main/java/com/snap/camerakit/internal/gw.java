package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gw implements ik3 {
    public final rl a;

    public gw(rl rlVar) {
        this.a = rlVar;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this.a.d, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.lazySet(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        rl rlVar = this.a;
        d04.a(rlVar.c);
        rlVar.a.a(th);
    }
}
