package com.snap.camerakit.internal;

import java.io.EOFException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class at1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ kl1 b;

    public at1(kl1 kl1Var, int i) {
        this.b = kl1Var;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws EOFException {
        try {
            l25.a.getClass();
            try {
                gk2 gk2Var = this.b.a;
                int i = this.a;
                gk2Var.getClass();
                if (!(i > 0)) {
                    throw new IllegalArgumentException("numMessages must be > 0");
                }
                if (gk2Var.n()) {
                    return;
                }
                gk2Var.k += (long) i;
                gk2Var.b();
            } catch (Throwable th) {
                try {
                    l25.a.getClass();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.b.l(th3);
        }
    }
}
