package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wu4 extends vo5 implements k41 {
    public gc0 c;

    public wu4(ik3 ik3Var) {
        super(ik3Var);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.vo5, com.snap.camerakit.internal.gc0
    public final void c() {
        set(4);
        this.b = null;
        this.c.c();
    }
}
