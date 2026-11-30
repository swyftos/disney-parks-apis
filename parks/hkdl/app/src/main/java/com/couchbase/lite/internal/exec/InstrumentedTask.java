package com.couchbase.lite.internal.exec;

import com.couchbase.lite.CouchbaseLiteError;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
