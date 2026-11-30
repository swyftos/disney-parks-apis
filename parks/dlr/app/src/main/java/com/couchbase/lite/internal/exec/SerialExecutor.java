package com.couchbase.lite.internal.exec;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.id.android.bridge.BridgeResult;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
class SerialExecutor implements ExecutionService.CloseableExecutor {
    private static final LogDomain DOMAIN = LogDomain.DATABASE;
    private final ThreadPoolExecutor executor;
    private final Deque<InstrumentedTask> pendingTasks = new LinkedList();
    private CountDownLatch stopLatch;

    SerialExecutor(ThreadPoolExecutor threadPoolExecutor) {
        Preconditions.assertNotNull(threadPoolExecutor, "executor");
        this.executor = threadPoolExecutor;
    }

    private void executeTask(InstrumentedTask instrumentedTask) {
        InstrumentedTask instrumentedTaskPeek = this.pendingTasks.peek();
        if (instrumentedTaskPeek == null) {
            return;
        }
        try {
            this.executor.execute(instrumentedTaskPeek);
        } catch (RuntimeException e) {
            Log.w(LogDomain.DATABASE, "Catastrophic executor failure (Serial Executor)!", e);
            if (!AbstractExecutionService.throttled()) {
                dumpState(instrumentedTask);
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNext() {
        CountDownLatch countDownLatch;
        synchronized (this) {
            executeTask(this.pendingTasks.remove());
            countDownLatch = this.pendingTasks.size() > 0 ? null : this.stopLatch;
        }
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public void dumpState(InstrumentedTask instrumentedTask) {
        ArrayList<InstrumentedTask> arrayList;
        LogDomain logDomain = DOMAIN;
        Log.w(logDomain, "==== Serial Executor");
        if (instrumentedTask != null) {
            Log.w(logDomain, "== Previous task: " + instrumentedTask, instrumentedTask.origin);
        }
        synchronized (this) {
            arrayList = new ArrayList(this.pendingTasks);
        }
        if (arrayList.isEmpty()) {
            Log.w(logDomain, "== Queue is empty");
        } else {
            Log.w(logDomain, "== Queued tasks (" + arrayList.size() + ")");
            int i = 0;
            for (InstrumentedTask instrumentedTask2 : arrayList) {
                Log.w(DOMAIN, "@" + i + ": " + instrumentedTask2, instrumentedTask2.origin);
                i++;
            }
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
                this.pendingTasks.add(new InstrumentedTask(runnable, new Runnable() { // from class: com.couchbase.lite.internal.exec.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.scheduleNext();
                    }
                }));
                if (this.pendingTasks.size() == 1) {
                    executeTask(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.couchbase.lite.internal.exec.ExecutionService.CloseableExecutor
    public int getPending() {
        int size;
        synchronized (this) {
            size = this.pendingTasks.size();
        }
        return size;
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
                if (this.pendingTasks.size() <= 0) {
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
        return "CBL serial executor";
    }
}
