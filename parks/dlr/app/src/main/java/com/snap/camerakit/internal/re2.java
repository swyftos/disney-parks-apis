package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class re2 implements ik3, gc0 {
    public final ik3 a;
    public gc0 b;
    public boolean c;

    public re2(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.c) {
            return;
        }
        try {
            if (nw4.a.b(obj)) {
                this.a.a(obj);
                return;
            }
            this.c = true;
            this.b.c();
            this.a.a();
        } catch (Throwable th) {
            lc4.a(th);
            this.b.c();
            a(th);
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
        if (this.c) {
            ud0.g(th);
        } else {
            this.c = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.a();
    }
}
