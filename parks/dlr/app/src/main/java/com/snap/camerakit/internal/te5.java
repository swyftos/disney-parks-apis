package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class te5 implements k41, gc0 {
    public final p1 a;
    public final Object b;
    public gc0 c;

    public te5(p1 p1Var, Object obj) {
        this.a = p1Var;
        this.b = obj;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        this.c = d04.DISPOSED;
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        this.c = d04.DISPOSED;
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        this.c = d04.DISPOSED;
        this.a.b(this.b);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
        this.c = d04.DISPOSED;
    }
}
