package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kf {
    public final /* synthetic */ j00 a;

    public kf(j00 j00Var) {
        this.a = j00Var;
    }

    public final void a() {
        if (this.a.b.decrementAndGet() == 0) {
            j00 j00Var = this.a;
            synchronized (j00Var) {
                try {
                    if (j00Var.b.get() != 0) {
                        return;
                    }
                    lg2 lg2Var = j00Var.d;
                    lg2 lg2Var2 = j00Var.e;
                    j00Var.d = null;
                    j00Var.e = null;
                    if (lg2Var != null) {
                        j00Var.a.d(lg2Var);
                    }
                    if (lg2Var2 != null) {
                        j00Var.a.b(lg2Var2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
