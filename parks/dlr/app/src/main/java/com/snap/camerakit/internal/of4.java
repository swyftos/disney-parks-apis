package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class of4 implements ik3, gc0 {
    public final k41 a;
    public gc0 b;
    public long c;
    public boolean d;

    public of4(k41 k41Var) {
        this.a = k41Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        long j = this.c;
        if (j != 0) {
            this.c = j + 1;
            return;
        }
        this.d = true;
        this.b.c();
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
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

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
        } else {
            this.d = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.a();
    }
}
