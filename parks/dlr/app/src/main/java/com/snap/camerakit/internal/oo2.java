package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oo2 implements ku3, gc0 {
    public final k41 a;
    public at0 b;
    public long c;
    public boolean d;

    public oo2(k41 k41Var) {
        this.a = k41Var;
    }

    @Override // com.snap.camerakit.internal.pi0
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
        this.b.b();
        this.b = xc1.CANCELLED;
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.b();
        this.b = xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            this.a.c(this);
            at0Var.a(1L);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b == xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
            return;
        }
        this.d = true;
        this.b = xc1.CANCELLED;
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.b = xc1.CANCELLED;
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.a();
    }
}
