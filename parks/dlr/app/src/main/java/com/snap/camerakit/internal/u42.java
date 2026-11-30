package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u42 implements ik3, gc0 {
    public final ik3 a;
    public gc0 b;
    public boolean c;

    public u42(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.c) {
            this.a.a(obj);
            return;
        }
        try {
            if (r80.a.b(obj)) {
                return;
            }
            this.c = true;
            this.a.a(obj);
        } catch (Throwable th) {
            lc4.a(th);
            this.b.c();
            this.a.a(th);
        }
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
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.a.a();
    }
}
