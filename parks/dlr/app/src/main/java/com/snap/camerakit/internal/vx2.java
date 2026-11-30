package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vx2 implements Executor, Runnable {
    public static final Logger d = Logger.getLogger(vx2.class.getName());
    public static final t32 e;
    public final Executor a;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public volatile int c = 0;

    static {
        t32 pn2Var;
        try {
            pn2Var = new id2(AtomicIntegerFieldUpdater.newUpdater(vx2.class, "c"));
        } catch (Throwable th) {
            d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            pn2Var = new pn2();
        }
        e = pn2Var;
    }

    public vx2(Executor executor) {
        gt0.a(executor, "'executor' must not be null.");
        this.a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.b.add((Runnable) gt0.a(runnable, "'r' must not be null."));
        if (e.a(this)) {
            try {
                this.a.execute(this);
            } catch (Throwable th) {
                this.b.remove(runnable);
                e.b(this);
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        try {
            Executor executor = this.a;
            while (executor == this.a && (runnable = (Runnable) this.b.poll()) != null) {
                try {
                    runnable.run();
                } catch (RuntimeException e2) {
                    d.log(Level.SEVERE, "Exception while executing runnable " + runnable, (Throwable) e2);
                }
            }
            t32 t32Var = e;
            t32Var.b(this);
            if (this.b.isEmpty() || !t32Var.a(this)) {
                return;
            }
            try {
                this.a.execute(this);
            } catch (Throwable th) {
                e.b(this);
                throw th;
            }
        } catch (Throwable th2) {
            e.b(this);
            throw th2;
        }
    }
}
