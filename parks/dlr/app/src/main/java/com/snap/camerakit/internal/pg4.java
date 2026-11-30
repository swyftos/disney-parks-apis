package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pg4 extends ae2 {
    public final rl3 b;

    public pg4(rl3 rl3Var) {
        this.b = rl3Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        try {
            Object obj = this.b.a;
            if (obj == null) {
                throw z14.a("Callable returned a null Throwable.");
            }
            er3 er3Var = z14.a;
            th = (Throwable) obj;
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th);
        } catch (Throwable th) {
            th = th;
            lc4.a(th);
        }
    }
}
