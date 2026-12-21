package com.couchbase.lite.internal.exec;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class AbstractExecutionService implements ExecutionService {
    private static final int DUMP_INTERVAL_MS = 2000;
    private static final Object DUMP_LOCK = new Object();
    private static long lastDump;
    private final ThreadPoolExecutor baseExecutor;
    private final ConcurrentExecutor concurrentExecutor;

    public static boolean throttled() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (DUMP_LOCK) {
            try {
                if (jCurrentTimeMillis - lastDump < 2000) {
                    return true;
                }
                lastDump = jCurrentTimeMillis;
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void dumpThreads() {
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        if (allStackTraces.isEmpty()) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Log.w(LogDomain.DATABASE, "==== Threads: " + allStackTraces.size());
        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
            Thread key = entry.getKey();
            LogDomain logDomain = LogDomain.DATABASE;
            StringBuilder sb = new StringBuilder();
            sb.append(key.equals(threadCurrentThread) ? "**" : "==");
            sb.append(" ");
            sb.append(key);
            sb.append("(");
            sb.append(key.getState());
            sb.append(")");
            Log.w(logDomain, sb.toString());
            for (StackTraceElement stackTraceElement : entry.getValue()) {
                Log.w(LogDomain.DATABASE, "      at " + stackTraceElement);
            }
        }
    }

    protected AbstractExecutionService(ThreadPoolExecutor threadPoolExecutor) {
        this.baseExecutor = threadPoolExecutor;
        this.concurrentExecutor = new ConcurrentExecutor(threadPoolExecutor);
    }

    @Override // com.couchbase.lite.internal.exec.ExecutionService
    public ExecutionService.CloseableExecutor getSerialExecutor() {
        return new SerialExecutor(this.baseExecutor);
    }

    @Override // com.couchbase.lite.internal.exec.ExecutionService
    public ExecutionService.CloseableExecutor getConcurrentExecutor() {
        return this.concurrentExecutor;
    }

    @Override // com.couchbase.lite.internal.exec.ExecutionService
    public void cancelDelayedTask(ExecutionService.Cancellable cancellable) {
        Preconditions.assertNotNull(cancellable, "cancellableTask");
        cancellable.cancel();
    }

    public void dumpState() {
        this.concurrentExecutor.dumpState(null);
    }
}
