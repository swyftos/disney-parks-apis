package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uz0 implements ik3, gc0 {
    public final j73 a;
    public gc0 b;

    public uz0(j73 j73Var) {
        this.a = j73Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        this.b = gc0Var;
        this.a.c(this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
    }
}
