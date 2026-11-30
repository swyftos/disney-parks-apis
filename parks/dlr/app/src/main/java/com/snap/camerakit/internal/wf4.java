package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wf4 implements j73, so1, lp {
    public final ik3 a;
    public gc0 b;

    public wf4(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        return 2;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
        this.b = d04.DISPOSED;
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return true;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        return null;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        this.b = d04.DISPOSED;
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        if (d04.a(this.b, gc0Var)) {
            this.b = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        this.b = d04.DISPOSED;
        this.a.a(th);
    }
}
