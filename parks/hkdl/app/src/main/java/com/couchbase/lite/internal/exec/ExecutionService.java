package com.couchbase.lite.internal.exec;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface ExecutionService {

    public interface Cancellable {
        void cancel();
    }

    public interface CloseableExecutor extends Executor {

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

        int getPending();

        boolean stop(long j, TimeUnit timeUnit);
    }

    void cancelDelayedTask(Cancellable cancellable);

    CloseableExecutor getConcurrentExecutor();

    Executor getDefaultExecutor();

    CloseableExecutor getSerialExecutor();

    Cancellable postDelayedOnExecutor(long j, Executor executor, Runnable runnable);
}
