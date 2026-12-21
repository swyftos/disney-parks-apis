package com.couchbase.lite.internal.exec;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface ExecutionService {

    public interface Cancellable {
        void cancel();
    }

    void cancelDelayedTask(Cancellable cancellable);

    CloseableExecutor getConcurrentExecutor();

    Executor getDefaultExecutor();

    CloseableExecutor getSerialExecutor();

    Cancellable postDelayedOnExecutor(long j, Executor executor, Runnable runnable);

    public interface CloseableExecutor extends Executor {
        int getPending();

        boolean stop(long j, TimeUnit timeUnit);

        public static class ExecutorClosedException extends RejectedExecutionException {
            public ExecutorClosedException() {
            }

            public ExecutorClosedException(String str) {
                super(str);
            }

            public ExecutorClosedException(String str, Throwable th) {
                super(str, th);
            }

            public ExecutorClosedException(Throwable th) {
                super(th);
            }
        }
    }
}
