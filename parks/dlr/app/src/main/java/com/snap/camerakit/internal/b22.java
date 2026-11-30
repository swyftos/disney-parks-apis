package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b22 extends ne2 {
    public final /* synthetic */ bc2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b22(bc2 bc2Var) {
        super(bc2Var.c.f);
        this.b = bc2Var;
    }

    @Override // com.snap.camerakit.internal.ne2
    public final void a() {
        l25.a.getClass();
        try {
            bc2 bc2Var = this.b;
            yn ynVar = bc2Var.c.b;
            if (bc2Var.b == null) {
                try {
                    bc2Var.a.a();
                } catch (Throwable th) {
                    bc2 bc2Var2 = this.b;
                    lg2 lg2VarE = lg2.f.b(th).e("Failed to call onReady.");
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
