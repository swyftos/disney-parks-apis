package com.adobe.marketing.mobile.assurance.internal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
abstract class h0<T> implements Runnable {
    private final LinkedBlockingQueue<T> a;
    private final ExecutorService b;
    private Future<?> c;
    private boolean d;
    private final Object e = new Object();

    h0(ExecutorService executorService, LinkedBlockingQueue<T> linkedBlockingQueue) {
        this.a = linkedBlockingQueue;
        this.b = executorService;
    }

    protected abstract boolean a();

    protected abstract void b(T t) throws InterruptedException;

    boolean c(T t) {
        boolean zOffer = this.a.offer(t);
        e();
        return zOffer;
    }

    protected abstract void d();

    protected void e() {
        Future<?> future;
        synchronized (this.e) {
            try {
                if (this.d && ((future = this.c) == null || future.isDone())) {
                    this.c = this.b.submit(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean f() {
        synchronized (this.e) {
            try {
                if (this.d) {
                    ed.t.a("Assurance", "EventChunker", "EventQueueWorker is already running.", new Object[0]);
                    return false;
                }
                this.d = true;
                d();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void g() {
        synchronized (this.e) {
            try {
                Future<?> future = this.c;
                if (future != null) {
                    future.cancel(true);
                    this.c = null;
                }
                this.d = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.clear();
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!Thread.interrupted() && a() && this.a.peek() != null) {
            try {
                b(this.a.poll());
            } catch (InterruptedException e) {
                ed.t.b("Assurance", "EventChunker", "Background worker thread(InboundEventWorker) interrupted: " + e.getLocalizedMessage(), new Object[0]);
                Thread.currentThread().interrupt();
            }
        }
        ed.t.a("Assurance", "EventChunker", "No more items to process. Finishing current job : %s for %s", Thread.currentThread().toString(), getClass().getSimpleName());
    }
}
