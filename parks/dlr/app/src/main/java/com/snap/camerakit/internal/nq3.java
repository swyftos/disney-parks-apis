package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nq3 implements Runnable {
    public static final /* synthetic */ boolean g = true;
    public final /* synthetic */ Collection a;
    public final /* synthetic */ zh5 b;
    public final /* synthetic */ Future c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Future e;
    public final /* synthetic */ mt0 f;

    public nq3(mt0 mt0Var, Collection collection, zh5 zh5Var, Future future, boolean z, Future future2) {
        this.f = mt0Var;
        this.a = collection;
        this.b = zh5Var;
        this.c = future;
        this.d = z;
        this.e = future2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lg2 lg2Var;
        for (zh5 zh5Var : this.a) {
            if (zh5Var != this.b) {
                zh5Var.a.d(mt0.G);
            }
        }
        Future future = this.c;
        if (future != null) {
            future.cancel(false);
            if (!this.d && this.f.r.decrementAndGet() == Integer.MIN_VALUE) {
                if (!g && this.f.s == null) {
                    throw new AssertionError();
                }
                hj4 hj4Var = this.f.c;
                hj4Var.b.add((Runnable) gt0.a(new zf3(this), "runnable is null"));
                hj4Var.a();
            }
        }
        Future future2 = this.e;
        if (future2 != null) {
            future2.cancel(false);
        }
        mt0 mt0Var = this.f;
        qd1 qd1Var = mt0Var.D.b.H;
        synchronized (qd1Var.a) {
            try {
                qd1Var.b.remove(mt0Var);
                if (qd1Var.b.isEmpty()) {
                    lg2Var = qd1Var.c;
                    qd1Var.b = new HashSet();
                } else {
                    lg2Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lg2Var != null) {
            qd1Var.d.G.d(lg2Var);
        }
    }
}
