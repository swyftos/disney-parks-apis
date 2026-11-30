package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kp implements k41, gc0 {
    public final j73 a;
    public gc0 b;

    public kp(j73 j73Var) {
        this.a = j73Var;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        this.b = d04.DISPOSED;
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        this.b = d04.DISPOSED;
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.k41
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

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        this.b = d04.DISPOSED;
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
        this.b = d04.DISPOSED;
    }
}
