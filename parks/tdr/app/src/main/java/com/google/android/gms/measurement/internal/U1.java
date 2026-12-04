package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U1 extends AbstractC1397p2 {
    private static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);
    private T1 c;
    private T1 d;
    private final PriorityBlockingQueue e;
    private final BlockingQueue f;
    private final Thread.UncaughtExceptionHandler g;
    private final Thread.UncaughtExceptionHandler h;
    private final Object i;
    private final Semaphore j;
    private volatile boolean k;

    U1(W1 w1) {
        super(w1);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.e = new PriorityBlockingQueue();
        this.f = new LinkedBlockingQueue();
        this.g = new R1(this, "Thread death: Uncaught exception on worker thread");
        this.h = new R1(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ boolean B(U1 u1) {
        boolean z = u1.k;
        return false;
    }

    private final void D(S1 s1) {
        synchronized (this.i) {
            try {
                this.e.add(s1);
                T1 t1 = this.c;
                if (t1 == null) {
                    T1 t2 = new T1(this, "Measurement Worker", this.e);
                    this.c = t2;
                    t2.setUncaughtExceptionHandler(this.g);
                    this.c.start();
                } else {
                    t1.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(Runnable runnable) throws IllegalStateException {
        k();
        C0819m.l(runnable);
        D(new S1(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        return Thread.currentThread() == this.c;
    }

    @Override // com.google.android.gms.measurement.internal.C1392o2
    public final void g() {
        if (Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.C1392o2
    public final void h() {
        if (Thread.currentThread() != this.c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1397p2
    protected final boolean j() {
        return false;
    }

    final Object r(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.a.a().z(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                this.a.b().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.a.b().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) throws IllegalStateException {
        k();
        C0819m.l(callable);
        S1 s1 = new S1(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.c) {
            D(s1);
            return s1;
        }
        if (!this.e.isEmpty()) {
            this.a.b().w().a("Callable skipped the worker queue.");
        }
        s1.run();
        return s1;
    }

    public final Future t(Callable callable) throws IllegalStateException {
        k();
        C0819m.l(callable);
        S1 s1 = new S1(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            s1.run();
            return s1;
        }
        D(s1);
        return s1;
    }

    public final void y(Runnable runnable) throws IllegalStateException {
        k();
        C0819m.l(runnable);
        S1 s1 = new S1(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            try {
                this.f.add(s1);
                T1 t1 = this.d;
                if (t1 == null) {
                    T1 t2 = new T1(this, "Measurement Network", this.f);
                    this.d = t2;
                    t2.setUncaughtExceptionHandler(this.h);
                    this.d.start();
                } else {
                    t1.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Runnable runnable) throws IllegalStateException {
        k();
        C0819m.l(runnable);
        D(new S1(this, runnable, false, "Task exception on worker thread"));
    }
}
