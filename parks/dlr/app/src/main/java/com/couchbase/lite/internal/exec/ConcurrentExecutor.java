package com.couchbase.lite.internal.exec;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.id.android.bridge.BridgeResult;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
class ConcurrentExecutor implements ExecutionService.CloseableExecutor {
    private static final LogDomain DOMAIN = LogDomain.DATABASE;
    private final ThreadPoolExecutor executor;
    private int running;
    private CountDownLatch stopLatch;

    ConcurrentExecutor(ThreadPoolExecutor threadPoolExecutor) {
        Preconditions.assertNotNull(threadPoolExecutor, "executor");
        this.executor = threadPoolExecutor;
    }

    private void executeTask(InstrumentedTask instrumentedTask) {
        try {
            this.executor.execute(instrumentedTask);
            this.running++;
        } catch (RuntimeException e) {
            Log.w(LogDomain.DATABASE, "Catastrophic executor failure (Concurrent Executor)!", e);
            if (!AbstractExecutionService.throttled()) {
                dumpState(instrumentedTask);
            }
            throw e;
        }
    }

    public void dumpState(InstrumentedTask instrumentedTask) {
        int i;
        synchronized (this) {
            i = this.running;
        }
        LogDomain logDomain = DOMAIN;
        Log.w(logDomain, "==== Concurrent Executor (" + i + ")");
        if (instrumentedTask != null) {
            Log.w(logDomain, "== Rejected task: " + instrumentedTask, instrumentedTask.origin);
        }
        ThreadPoolExecutor threadPoolExecutor = this.executor;
        if (threadPoolExecutor instanceof CBLExecutor) {
            ((CBLExecutor) threadPoolExecutor).dumpState();
        }
        AbstractExecutionService.dumpThreads();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Preconditions.assertNotNull(runnable, "task");
        synchronized (this) {
            try {
                if (this.stopLatch != null) {
                    throw new ExecutionService.CloseableExecutor.ExecutorClosedException("Executor has been stopped");
                }
                executeTask(new InstrumentedTask(runnable, new Runnable() { // from class: com.couchbase.lite.internal.exec.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.finishTask();
                    }
                }));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void finishTask() {
        synchronized (this) {
            try {
                int i = this.running - 1;
                this.running = i;
                if (i > 0) {
                    return;
                }
                CountDownLatch countDownLatch = this.stopLatch;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.couchbase.lite.internal.exec.ExecutionService.CloseableExecutor
    public int getPending() {
        return this.executor.getQueue().size();
    }

    @Override // com.couchbase.lite.internal.exec.ExecutionService.CloseableExecutor
    public boolean stop(long j, TimeUnit timeUnit) {
        Preconditions.assertNotNegative(j, BridgeResult.TIMEOUT);
        Preconditions.assertNotNull(timeUnit, "time unit");
        synchronized (this) {
            try {
                if (this.stopLatch == null) {
                    this.stopLatch = new CountDownLatch(1);
                }
                if (this.running <= 0) {
                    return true;
                }
                CountDownLatch countDownLatch = this.stopLatch;
                try {
                    return countDownLatch.await(j, timeUnit);
                } catch (InterruptedException unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "CBL concurrent executor";
    }
}
