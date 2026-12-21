package com.couchbase.lite.internal.exec;

import com.couchbase.lite.CouchbaseLiteError;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InstrumentedTask implements Runnable {
    private static final AtomicLong ID = new AtomicLong(0);
    private volatile long completedAt;
    private volatile long finishedAt;
    private final Runnable onComplete;
    private volatile long startedAt;
    private final Runnable task;
    final Exception origin = null;
    private final long createdAt = System.currentTimeMillis();
    private final long id = ID.incrementAndGet();

    public InstrumentedTask(Runnable runnable, Runnable runnable2) {
        this.task = runnable;
        this.onComplete = runnable2;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            if (this.startedAt != 0) {
                throw new CouchbaseLiteError("Attempt to execute a task multiple times");
            }
            this.startedAt = System.currentTimeMillis();
        }
        try {
            this.task.run();
            this.finishedAt = System.currentTimeMillis();
        } finally {
            Runnable runnable = this.onComplete;
            if (runnable != null) {
                runnable.run();
            }
            this.completedAt = System.currentTimeMillis();
        }
    }

    public String toString() {
        return "task[#" + this.id + " @" + this.createdAt + "(" + this.startedAt + "<" + this.finishedAt + "<" + this.completedAt + "):" + this.task + "]";
    }
}
