package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hx4 implements ir3 {
    public final /* synthetic */ ir3 a;
    public final /* synthetic */ i75 b;

    public hx4(i75 i75Var, ir3 ir3Var) {
        this.b = i75Var;
        this.a = ir3Var;
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void b(jg1 jg1Var) {
        this.a.b(jg1Var);
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void c(fq1 fq1Var) {
        this.a.c(fq1Var);
    }

    public final String toString() {
        return new lx0(hx4.class.getSimpleName()).a(this.a, "delegate").toString();
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void a(lg2 lg2Var, ug3 ug3Var, jg1 jg1Var) {
        bp1 bp1Var = this.b.b.b;
        if (lg2Var.f()) {
            bp1Var.c.a();
        } else {
            bp1Var.d.a();
        }
        this.a.a(lg2Var, ug3Var, jg1Var);
    }
}
