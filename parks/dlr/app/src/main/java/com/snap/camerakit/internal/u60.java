package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u60 extends v21 implements ku3 {
    public final gt1 h;
    public final g91 i;
    public final d54 j;
    public long k;

    public u60(gt1 gt1Var, g91 g91Var, d54 d54Var) {
        this.h = gt1Var;
        this.i = g91Var;
        this.j = d54Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        xc1.a(this.j.b);
        this.h.a();
    }

    @Override // com.snap.camerakit.internal.v21, com.snap.camerakit.internal.at0
    public final void b() {
        super.b();
        xc1.a(this.j.b);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.k++;
        this.h.a(obj);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        e(bd0.INSTANCE);
        long j = this.k;
        if (j != 0) {
            this.k = 0L;
            c(j);
        }
        d54 d54Var = this.j;
        xc1.a(d54Var.b, d54Var.c, 1L);
        this.i.a((Object) th);
    }
}
