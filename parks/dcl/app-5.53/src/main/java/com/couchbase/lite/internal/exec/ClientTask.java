package com.couchbase.lite.internal.exec;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ClientTask<T> {
    private static final CBLExecutor EXECUTOR;
    public static final int MAX_POOL_SIZE;
    private Exception err;
    private T result;
    private final Callable<T> task;

    static {
        int i = (CBLExecutor.CPU_COUNT * 2) + 1;
        MAX_POOL_SIZE = i;
        EXECUTOR = new CBLExecutor("Client worker", 0, i, new SynchronousQueue());
    }

    public ClientTask(Callable<T> callable) {
        this.task = callable;
    }

    public void execute() {
        execute(30L, TimeUnit.SECONDS);
    }

    public void execute(long j, TimeUnit timeUnit) {
        FutureTask futureTask = new FutureTask(this.task);
        try {
            EXECUTOR.execute(new InstrumentedTask(futureTask, null));
            try {
                this.result = (T) futureTask.get(j, timeUnit);
            } catch (ExecutionException e) {
                setFailure(e.getCause());
            } catch (Throwable th) {
                setFailure(th);
            }
        } catch (Throwable th2) {
            if (CouchbaseLiteInternal.debugging()) {
                EXECUTOR.dumpState();
            }
            setFailure(th2);
        }
    }

    public T getResult() {
        return this.result;
    }

    public Exception getFailure() {
        return this.err;
    }

    private void setFailure(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        if (th == null || this.err != null) {
            return;
        }
        this.err = (Exception) th;
    }
}
