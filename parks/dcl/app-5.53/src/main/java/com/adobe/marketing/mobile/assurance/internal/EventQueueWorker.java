package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.services.Log;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
abstract class EventQueueWorker<T> implements Runnable {
    private static final String LOG_TAG = "EventChunker";
    private final Object activenessMutex = new Object();
    private final ExecutorService executorService;
    private Future<?> future;
    private boolean isActive;
    private final LinkedBlockingQueue<T> workQueue;

    interface EventChunker<T, V> {
        List<V> chunk(T t);
    }

    protected abstract boolean canWork();

    protected abstract void doWork(T t) throws InterruptedException;

    protected abstract void prepare();

    EventQueueWorker(ExecutorService executorService, LinkedBlockingQueue<T> linkedBlockingQueue) {
        this.workQueue = linkedBlockingQueue;
        this.executorService = executorService;
    }

    boolean offer(T t) {
        boolean zOffer = this.workQueue.offer(t);
        resume();
        return zOffer;
    }

    boolean start() {
        synchronized (this.activenessMutex) {
            try {
                if (this.isActive) {
                    Log.debug("Assurance", LOG_TAG, "EventQueueWorker is already running.", new Object[0]);
                    return false;
                }
                this.isActive = true;
                prepare();
                resume();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!Thread.interrupted() && canWork() && this.workQueue.peek() != null) {
            try {
                doWork(this.workQueue.poll());
            } catch (InterruptedException e) {
                Log.error("Assurance", LOG_TAG, "Background worker thread(InboundEventWorker) interrupted: " + e.getLocalizedMessage(), new Object[0]);
                Thread.currentThread().interrupt();
            }
        }
        Log.debug("Assurance", LOG_TAG, "No more items to process. Finishing current job : %s for %s", Thread.currentThread().toString(), getClass().getSimpleName());
    }

    void stop() {
        synchronized (this.activenessMutex) {
            try {
                Future<?> future = this.future;
                if (future != null) {
                    future.cancel(true);
                    this.future = null;
                }
                this.isActive = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.workQueue.clear();
    }

    protected void resume() {
        Future<?> future;
        synchronized (this.activenessMutex) {
            try {
                if (this.isActive && ((future = this.future) == null || future.isDone())) {
                    this.future = this.executorService.submit(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
