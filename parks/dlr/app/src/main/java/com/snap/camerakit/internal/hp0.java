package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hp0 implements ik3 {
    public final lu a;
    public final ik3 b;
    public boolean c;
    public final /* synthetic */ iz0 d;

    public hp0(iz0 iz0Var, lu luVar, ik3 ik3Var) {
        this.d = iz0Var;
        this.a = luVar;
        this.b = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.b(this.a, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.c) {
            ud0.g(th);
        } else {
            this.c = true;
            this.b.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.d.a.d(new ve0(this));
    }
}
