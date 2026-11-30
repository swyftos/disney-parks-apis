package com.launchdarkly.sdk.android;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class v0<T> implements Future<T> {
    private volatile T a = null;
    private volatile Throwable b = null;
    private volatile boolean c = false;
    private final Object d = new Object();
    private List<Runnable> e = new ArrayList();

    v0() {
    }

    private List<Runnable> a(T t, Throwable th) {
        synchronized (this.d) {
            try {
                if (this.c) {
                    return null;
                }
                this.a = t;
                this.b = th;
                this.c = true;
                List<Runnable> list = this.e;
                this.e = null;
                this.d.notifyAll();
                return list;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void b(List<Runnable> list) {
        if (list != null) {
            Iterator<Runnable> it = list.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
    }

    void c(T t) {
        b(a(t, null));
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    void d(Throwable th) {
        b(a(null, th));
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        synchronized (this.d) {
            while (!this.c) {
                try {
                    this.d.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (this.b == null) {
            return this.a;
        }
        throw new ExecutionException(this.b);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.c;
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        long jNanoTime = System.nanoTime() + nanos;
        synchronized (this.d) {
            while (!this.c && nanos > 0) {
                try {
                    TimeUnit.NANOSECONDS.timedWait(this.d, nanos);
                    nanos = jNanoTime - System.nanoTime();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (this.c) {
            if (this.b == null) {
                return this.a;
            }
            throw new ExecutionException(this.b);
        }
        throw new TimeoutException("LDAwaitFuture timed out awaiting completion");
    }
}
