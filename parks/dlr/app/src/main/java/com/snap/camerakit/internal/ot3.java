package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ot3 implements ik3 {
    public final ik3 a;
    public final bd4 b;
    public boolean d = true;
    public final lu c = new lu();

    public ot3(ik3 ik3Var, bd4 bd4Var) {
        this.a = ik3Var;
        this.b = bd4Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.d) {
            this.d = false;
        }
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        lu luVar = this.c;
        luVar.getClass();
        d04.b(luVar, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.b.d(this);
        } else {
            this.a.a();
        }
    }
}
