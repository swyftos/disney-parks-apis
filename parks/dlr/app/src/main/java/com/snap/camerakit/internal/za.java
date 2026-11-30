package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class za implements p1 {
    public final p1 a;
    public final ii b;
    public boolean c;

    public za(p1 p1Var, ii iiVar) {
        this.a = p1Var;
        this.b = iiVar;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        if (this.c) {
            ud0.g(th);
        } else {
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        if (this.c) {
            return;
        }
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        try {
            this.b.accept(gc0Var);
            this.a.c(gc0Var);
        } catch (Throwable th) {
            lc4.a(th);
            this.c = true;
            gc0Var.c();
            p1 p1Var = this.a;
            p1Var.c(m16.INSTANCE);
            p1Var.a(th);
        }
    }
}
