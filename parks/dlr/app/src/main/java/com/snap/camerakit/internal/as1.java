package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class as1 extends ne2 {
    public final /* synthetic */ lg2 b;
    public final /* synthetic */ jg1 c;
    public final /* synthetic */ bc2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as1(bc2 bc2Var, lg2 lg2Var, jg1 jg1Var) {
        super(bc2Var.c.f);
        this.d = bc2Var;
        this.b = lg2Var;
        this.c = jg1Var;
    }

    @Override // com.snap.camerakit.internal.ne2
    public final void a() {
        l25.a.getClass();
        try {
            yn ynVar = this.d.c.b;
            b();
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b() {
        this.d.c.g.b();
        lg2 lg2Var = this.b;
        jg1 jg1Var = this.c;
        lg2 lg2Var2 = this.d.b;
        if (lg2Var2 != null) {
            jg1Var = new jg1();
            lg2Var = lg2Var2;
        }
        try {
            bc2 bc2Var = this.d;
            em2 em2Var = bc2Var.c;
            p30 p30Var = bc2Var.a;
            em2Var.getClass();
            p30Var.c(lg2Var, jg1Var);
        } finally {
            bp1 bp1Var = this.d.c.e;
            if (lg2Var.f()) {
                bp1Var.c.a();
            } else {
                bp1Var.d.a();
            }
        }
    }
}
