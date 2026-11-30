package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vd2 implements ik3, gc0 {
    public final k41 a;
    public gc0 b;
    public Object c;

    public vd2(k41 k41Var) {
        this.a = k41Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.c = obj;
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
        return this.b == d04.DISPOSED;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.b = d04.DISPOSED;
        this.c = null;
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.c();
        this.b = d04.DISPOSED;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.b = d04.DISPOSED;
        Object obj = this.c;
        if (obj != null) {
            this.c = null;
            this.a.b(obj);
        } else {
            this.a.a();
        }
    }
}
