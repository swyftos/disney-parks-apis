package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class te1 implements Runnable {
    public final zi2 a;
    public volatile AtomicInteger b = new AtomicInteger(0);
    public final /* synthetic */ z82 c;

    public te1(z82 z82Var, zi2 zi2Var) {
        this.c = z82Var;
        this.a = zi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r06 r06Var;
        String strConcat = "OkHttp ".concat(this.c.b.a.e());
        z82 z82Var = this.c;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            z82Var.f.i();
            boolean z = false;
            try {
                try {
                    try {
                        this.a.a(z82Var, z82Var.g());
                        r06Var = z82Var.a.a;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            u21 u21Var = u21.a;
                            u21 u21Var2 = u21.a;
                            String str = "Callback failure for " + z82.c(z82Var);
                            u21Var2.getClass();
                            u21.d(str, 4, e);
                        } else {
                            this.a.b(z82Var, e);
                        }
                        r06Var = z82Var.a.a;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        z82Var.d();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            lo4.a(iOException, th);
                            this.a.b(z82Var, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    z82Var.a.a.f(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            r06Var.f(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
