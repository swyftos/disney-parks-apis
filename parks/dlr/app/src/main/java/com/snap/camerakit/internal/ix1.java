package com.snap.camerakit.internal;

import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ix1 implements Runnable {
    public final /* synthetic */ m72 a;

    public ix1(m72 m72Var) {
        this.a = m72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wi0 wi0VarA;
        long jNanoTime;
        while (true) {
            m72 m72Var = this.a;
            synchronized (m72Var) {
                wi0VarA = m72Var.a();
            }
            if (wi0VarA == null) {
                return;
            }
            dd1 dd1Var = wi0VarA.c;
            vc0.d(dd1Var);
            m72 m72Var2 = this.a;
            boolean zIsLoggable = m72.i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                jn1 jn1Var = dd1Var.a.a;
                jNanoTime = System.nanoTime();
                ht0.b(wi0VarA, dd1Var, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                m72.d(m72Var2, wi0VarA);
                if (zIsLoggable) {
                    jn1 jn1Var2 = dd1Var.a.a;
                    ht0.b(wi0VarA, dd1Var, "finished run in ".concat(ht0.a(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th) {
                try {
                    m72Var2.a.a.execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        jn1 jn1Var3 = dd1Var.a.a;
                        ht0.b(wi0VarA, dd1Var, "failed a run in ".concat(ht0.a(System.nanoTime() - jNanoTime)));
                    }
                    throw th2;
                }
            }
        }
    }
}
