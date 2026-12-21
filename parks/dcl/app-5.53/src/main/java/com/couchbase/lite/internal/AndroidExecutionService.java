package com.couchbase.lite.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.audio.DefaultAudioSink$StreamEventCallbackV29$;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.exec.AbstractExecutionService;
import com.couchbase.lite.internal.exec.CBLExecutor;
import com.couchbase.lite.internal.exec.ExecutionService;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AndroidExecutionService extends AbstractExecutionService {
    private final Handler mainHandler;
    private final Executor mainThreadExecutor;

    private static final class CancellableTask implements ExecutionService.Cancellable {
        private final Handler handler;
        private final Runnable task;

        private CancellableTask(Handler handler, Runnable runnable) {
            Preconditions.assertNotNull(handler, "handler");
            Preconditions.assertNotNull(runnable, "task");
            this.handler = handler;
            this.task = runnable;
        }

        @Override // com.couchbase.lite.internal.exec.ExecutionService.Cancellable
        public void cancel() {
            this.handler.removeCallbacks(this.task);
        }
    }

    public AndroidExecutionService() {
        this(new CBLExecutor("CBL worker"));
    }

    public AndroidExecutionService(ThreadPoolExecutor threadPoolExecutor) {
        super(threadPoolExecutor);
        Handler handler = new Handler(Looper.getMainLooper());
        this.mainHandler = handler;
        Objects.requireNonNull(handler);
        this.mainThreadExecutor = new DefaultAudioSink$StreamEventCallbackV29$.ExternalSyntheticLambda0(handler);
    }

    @Override // com.couchbase.lite.internal.exec.ExecutionService
    public Executor getDefaultExecutor() {
        return this.mainThreadExecutor;
    }

    @Override // com.couchbase.lite.internal.exec.ExecutionService
    public ExecutionService.Cancellable postDelayedOnExecutor(final long j, final Executor executor, final Runnable runnable) {
        Preconditions.assertNotNull(executor, "executor");
        Preconditions.assertNotNull(runnable, "task");
        Runnable runnable2 = new Runnable() { // from class: com.couchbase.lite.internal.AndroidExecutionService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AndroidExecutionService.m441$r8$lambda$S2rKkltbE9bmOiff99_20UIlmE(executor, runnable, j);
            }
        };
        this.mainHandler.postDelayed(runnable2, j);
        return new CancellableTask(this.mainHandler, runnable2);
    }

    /* JADX INFO: renamed from: $r8$lambda$S2rKkltbE9b-mOiff99_20UIlmE, reason: not valid java name */
    public static /* synthetic */ void m441$r8$lambda$S2rKkltbE9bmOiff99_20UIlmE(Executor executor, Runnable runnable, long j) {
        try {
            executor.execute(runnable);
        } catch (ExecutionService.CloseableExecutor.ExecutorClosedException unused) {
            Log.w(LogDomain.DATABASE, "Scheduled on closed executor: " + runnable + ", " + executor);
        } catch (RejectedExecutionException e) {
            if (AbstractExecutionService.throttled()) {
                return;
            }
            Log.w(LogDomain.DATABASE, "Execution rejected after delay: " + j, e);
            AbstractExecutionService.dumpThreads();
        }
    }
}
