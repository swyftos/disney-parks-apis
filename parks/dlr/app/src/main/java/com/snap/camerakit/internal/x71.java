package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x71 extends ne2 {
    public final /* synthetic */ jg1 b;
    public final /* synthetic */ bc2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x71(bc2 bc2Var, jg1 jg1Var) {
        super(bc2Var.c.f);
        this.c = bc2Var;
        this.b = jg1Var;
    }

    @Override // com.snap.camerakit.internal.ne2
    public final void a() {
        l25.a.getClass();
        try {
            bc2 bc2Var = this.c;
            yn ynVar = bc2Var.c.b;
            if (bc2Var.b == null) {
                try {
                    bc2Var.a.b(this.b);
                } catch (Throwable th) {
                    bc2 bc2Var2 = this.c;
                    lg2 lg2VarE = lg2.f.b(th).e("Failed to read headers");
                    bc2Var2.b = lg2VarE;
                    bc2Var2.c.j.d(lg2VarE);
                }
            }
            l25.a.getClass();
        } catch (Throwable th2) {
            try {
                l25.a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
