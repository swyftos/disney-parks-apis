package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fl5 extends vo5 implements p1 {
    public gc0 c;

    public fl5(ik3 ik3Var) {
        super(ik3Var);
    }

    @Override // com.snap.camerakit.internal.p1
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
