package com.snap.camerakit.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xw0 implements Callable, gc0 {
    public static final FutureTask f = new FutureTask(oi4.b, null);
    public final Runnable a;
    public final ScheduledExecutorService d;
    public Thread e;
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference b = new AtomicReference();

    public xw0(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.a = runnable;
        this.d = scheduledExecutorService;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        AtomicReference atomicReference = this.c;
        FutureTask futureTask = f;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.e != Thread.currentThread());
        }
        Future future2 = (Future) this.b.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.e != Thread.currentThread());
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Future future;
        this.e = Thread.currentThread();
        try {
            this.a.run();
            this.e = null;
            Future futureSubmit = this.d.submit(this);
            do {
                future = (Future) this.b.get();
                if (future == f) {
                    futureSubmit.cancel(this.e != Thread.currentThread());
                    break;
                }
            } while (!a0.d1.a(this.b, future, futureSubmit));
            return null;
        } catch (Throwable th) {
            this.e = null;
            ud0.g(th);
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.get() == f;
    }
}
