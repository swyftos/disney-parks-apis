package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f93 extends AtomicReference implements Runnable, mo2 {
    public final bu3 a;
    public lu b;
    public long c;
    public boolean d;
    public boolean e;

    public f93(bu3 bu3Var) {
        this.a = bu3Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        d04.a(this, (gc0) obj);
        synchronized (this.a) {
            try {
                if (this.e) {
                    mw mwVar = (mw) this.a.b;
                    u1 u1Var = (u1) mwVar.c.get();
                    if (u1Var != null && u1Var.o()) {
                        a0.d1.a(mwVar.c, u1Var, (Object) null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.J(this);
    }
}
