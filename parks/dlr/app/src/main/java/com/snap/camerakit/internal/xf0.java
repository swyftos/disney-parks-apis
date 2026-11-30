package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xf0 implements ik3, gc0 {
    public final k41 a;
    public gc0 b;
    public Object c;
    public boolean d;

    public xf0(k41 k41Var) {
        this.a = k41Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            this.c = obj;
            return;
        }
        this.d = true;
        this.b.c();
        this.a.a(new IllegalArgumentException("Sequence contains more than one element!"));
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
        Object obj = this.c;
        this.c = null;
        if (obj == null) {
            this.a.a();
        } else {
            this.a.b(obj);
        }
    }
}
