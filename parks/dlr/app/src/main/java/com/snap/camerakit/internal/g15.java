package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g15 extends bz5 implements p1 {
    public gc0 c;

    public g15(ku3 ku3Var) {
        super(ku3Var);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.bz5, com.snap.camerakit.internal.at0
    public final void b() {
        set(4);
        this.b = null;
        this.c.c();
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            this.a.d(this);
        }
    }
}
