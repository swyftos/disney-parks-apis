package com.couchbase.lite.internal.exec;

import androidx.lifecycle.viewmodel.internal.ViewModelImpl$;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CBLExecutor extends ThreadPoolExecutor implements AutoCloseable {
    public static final int CPU_COUNT;
    public static final int POOL_SIZE;
    private float m2;
    private long n;
    private final String name;
    private int qSizeMax;
    private float qSizeMean;
    private float qSizeVariance;

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        ViewModelImpl$.ExternalSyntheticAutoCloseableForwarder1.m(this);
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        POOL_SIZE = Math.max(4, iAvailableProcessors - 1);
    }

    public static class Stats {
        public final long completedTasks;
        public final int corePoolSize;
        public final boolean isShutdown;
        public final boolean isTerminated;
        public final boolean isTerminating;
        public final int largestPoolSize;
        public final int maxPoolSize;
        public final int poolSize;
        public final int qCurSize;
        public final int qMaxSize;
        public final float qMeanSize;
        public final double qSizeSD;
        public final long totalTasks;

        public Stats(boolean z, boolean z2, boolean z3, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, float f, double d) {
            this.isShutdown = z;
            this.isTerminating = z2;
            this.isTerminated = z3;
            this.totalTasks = j;
            this.completedTasks = j2;
            this.poolSize = i;
            this.corePoolSize = i2;
            this.largestPoolSize = i3;
            this.maxPoolSize = i4;
            this.qCurSize = i5;
            this.qMaxSize = i6;
            this.qMeanSize = f;
            this.qSizeSD = d;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CBLExecutor(String str) {
        int i = POOL_SIZE;
        this(str, i, i, new LinkedBlockingQueue());
    }

    public CBLExecutor(String str, int i, int i2, BlockingQueue<Runnable> blockingQueue) {
        this(str, i, i2, 30L, blockingQueue);
    }

    public CBLExecutor(String str, int i, int i2, long j, BlockingQueue<Runnable> blockingQueue) {
        super(i, i2, j, TimeUnit.SECONDS, blockingQueue, new AnonymousClass1(str));
        allowCoreThreadTimeOut(true);
        this.name = str;
    }

    /* JADX INFO: renamed from: com.couchbase.lite.internal.exec.CBLExecutor$1, reason: invalid class name */
    class AnonymousClass1 implements ThreadFactory {
        private final AtomicInteger threadId = new AtomicInteger(0);
        private final String threadName;
        final /* synthetic */ String val$name;

        AnonymousClass1(String str) {
            this.val$name = str;
            this.threadName = str + " #";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            final Thread thread = new Thread(runnable, this.threadName + this.threadId.incrementAndGet());
            thread.setDaemon(true);
            thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.couchbase.lite.internal.exec.CBLExecutor$1$$ExternalSyntheticLambda0
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread2, Throwable th) {
                    Log.e(LogDomain.DATABASE, "Uncaught exception on thread %s", th, thread.getName());
                }
            });
            Log.i(LogDomain.DATABASE, "New thread: %s", thread.getName());
            return thread;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        try {
            super.execute(runnable);
        } finally {
            computeQueueStats();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public String toString() {
        return "CBLExecutor{" + this.name + "}";
    }

    public void dumpState() {
        String str;
        Stats stats = getStats();
        LogDomain logDomain = LogDomain.DATABASE;
        String str2 = this.name;
        if (stats.isShutdown) {
            str = "x";
        } else if (stats.isTerminated) {
            str = "-";
        } else {
            str = stats.isTerminating ? "o" : "+";
        }
        Log.w(logDomain, "==== CBL Executor \"%s\" (%s)", str2, str);
        Log.w(logDomain, "== Tasks: %d, %d", Long.valueOf(stats.totalTasks), Long.valueOf(stats.completedTasks));
        Log.w(logDomain, "== Pool: %d, %d, %d, %d", Integer.valueOf(stats.poolSize), Integer.valueOf(stats.corePoolSize), Integer.valueOf(stats.largestPoolSize), Integer.valueOf(stats.maxPoolSize));
        Log.w(logDomain, "== Queue: %d, %d, %.2f, %.4f", Integer.valueOf(stats.qCurSize), Integer.valueOf(stats.qMaxSize), Float.valueOf(stats.qMeanSize), Double.valueOf(stats.qSizeSD));
        int i = 0;
        for (Runnable runnable : new ArrayList(getQueue())) {
            Log.w(LogDomain.DATABASE, "@%d: %s", !(runnable instanceof InstrumentedTask) ? null : ((InstrumentedTask) runnable).origin, Integer.valueOf(i), runnable);
            i++;
        }
    }

    public Stats getStats() {
        int i;
        float f;
        double d;
        synchronized (this.name) {
            i = this.qSizeMax;
            f = this.qSizeMean;
            d = this.qSizeVariance;
        }
        return new Stats(isShutdown(), isTerminating(), isTerminated(), getTaskCount(), getCompletedTaskCount(), getPoolSize(), getCorePoolSize(), getLargestPoolSize(), getMaximumPoolSize(), getQueue().size(), i, f, Math.sqrt(d));
    }

    private void computeQueueStats() {
        int size = getQueue().size();
        synchronized (this.name) {
            try {
                if (this.qSizeMax < size) {
                    this.qSizeMax = size;
                }
                long j = this.n;
                long j2 = 1 + j;
                this.n = j2;
                float f = size;
                float f2 = this.qSizeMean;
                float f3 = f - f2;
                float f4 = f2 + (f3 / j2);
                this.qSizeMean = f4;
                float f5 = this.m2 + (f3 * (f - f4));
                this.m2 = f5;
                if (j2 > 2) {
                    this.qSizeVariance = f5 / j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
