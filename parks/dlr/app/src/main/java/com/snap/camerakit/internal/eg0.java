package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eg0 implements ik3, gc0 {
    public final ik3 a;
    public boolean b;
    public gc0 c;
    public long d = 1;

    public eg0(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.b) {
            return;
        }
        long j = this.d;
        long j2 = j - 1;
        this.d = j2;
        if (j > 0) {
            boolean z = j2 == 0;
            this.a.a(obj);
            if (z) {
                a();
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            if (this.d != 0) {
                this.a.c(this);
                return;
            }
            this.b = true;
            gc0Var.c();
            ik3 ik3Var = this.a;
            ik3Var.c(m16.INSTANCE);
            ik3Var.a();
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.b) {
            ud0.g(th);
            return;
        }
        this.b = true;
        this.c.c();
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c.c();
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
    }
}
