package com.snap.camerakit.internal;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r72 implements Executor {
    public final vi1 a;
    public Executor b;

    public r72(vi1 vi1Var) {
        this.a = vi1Var;
    }

    public final synchronized void a() {
        Executor executor = this.b;
        if (executor != null) {
            this.a.a(executor);
            this.b = null;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor;
        synchronized (this) {
            try {
                if (this.b == null) {
                    Executor executor2 = (Executor) this.a.a();
                    Executor executor3 = this.b;
                    if (executor2 == null) {
                        throw new NullPointerException(yv3.a("%s.getObject()", executor3));
                    }
                    this.b = executor2;
                }
                executor = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        executor.execute(runnable);
    }
}
