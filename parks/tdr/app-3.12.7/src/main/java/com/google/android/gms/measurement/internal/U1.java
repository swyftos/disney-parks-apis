package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U1 extends AbstractC3186p2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicLong f29745l = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T1 f29746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T1 f29747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f29748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue f29749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f29750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f29751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f29752i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Semaphore f29753j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f29754k;

    U1(W1 w10) {
        super(w10);
        this.f29752i = new Object();
        this.f29753j = new Semaphore(2);
        this.f29748e = new PriorityBlockingQueue();
        this.f29749f = new LinkedBlockingQueue();
        this.f29750g = new R1(this, "Thread death: Uncaught exception on worker thread");
        this.f29751h = new R1(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ boolean B(U1 u10) {
        boolean z10 = u10.f29754k;
        return false;
    }

    private final void D(S1 s10) {
        synchronized (this.f29752i) {
            try {
                this.f29748e.add(s10);
                T1 t10 = this.f29746c;
                if (t10 == null) {
                    T1 t11 = new T1(this, "Measurement Worker", this.f29748e);
                    this.f29746c = t11;
                    t11.setUncaughtExceptionHandler(this.f29750g);
                    this.f29746c.start();
                } else {
                    t10.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(Runnable runnable) throws IllegalStateException {
        k();
        C2608m.l(runnable);
        D(new S1(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        return Thread.currentThread() == this.f29746c;
    }

    @Override // com.google.android.gms.measurement.internal.C3181o2
    public final void g() {
        if (Thread.currentThread() != this.f29747d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3181o2
    public final void h() {
        if (Thread.currentThread() != this.f29746c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3186p2
    protected final boolean j() {
        return false;
    }

    final Object r(AtomicReference atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f30193a.a().z(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                this.f30193a.b().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f30193a.b().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) throws IllegalStateException {
        k();
        C2608m.l(callable);
        S1 s10 = new S1(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.f29746c) {
            D(s10);
            return s10;
        }
        if (!this.f29748e.isEmpty()) {
            this.f30193a.b().w().a("Callable skipped the worker queue.");
        }
        s10.run();
        return s10;
    }

    public final Future t(Callable callable) throws IllegalStateException {
        k();
        C2608m.l(callable);
        S1 s10 = new S1(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f29746c) {
            s10.run();
            return s10;
        }
        D(s10);
        return s10;
    }

    public final void y(Runnable runnable) throws IllegalStateException {
        k();
        C2608m.l(runnable);
        S1 s10 = new S1(this, runnable, false, "Task exception on network thread");
        synchronized (this.f29752i) {
            try {
                this.f29749f.add(s10);
                T1 t10 = this.f29747d;
                if (t10 == null) {
                    T1 t11 = new T1(this, "Measurement Network", this.f29749f);
                    this.f29747d = t11;
                    t11.setUncaughtExceptionHandler(this.f29751h);
                    this.f29747d.start();
                } else {
                    t10.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Runnable runnable) throws IllegalStateException {
        k();
        C2608m.l(runnable);
        D(new S1(this, runnable, false, "Task exception on worker thread"));
    }
}
