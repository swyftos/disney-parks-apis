package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z44 implements p1, gc0 {
    public final p1 a;
    public gc0 b;

    public z44(p1 p1Var) {
        this.a = p1Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        if (d04.a(this.b, gc0Var)) {
            this.b = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
    }
}
