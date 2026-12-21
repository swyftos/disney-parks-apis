package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.v7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0341v7 {

    @NotNull
    public final ThreadPoolExecutor a;

    @NotNull
    public final Logger b;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.v7$a */
    public static final class a {
        @NotNull
        public final ThreadPoolExecutor a(int i, @NotNull TimeUnit timeUnit, @NotNull ArrayBlockingQueue arrayBlockingQueue, @NotNull ThreadPoolExecutor.AbortPolicy abortPolicy, @NotNull final String str) {
            Intrinsics.checkNotNullParameter(timeUnit, "unit");
            Intrinsics.checkNotNullParameter(arrayBlockingQueue, "workQueue");
            Intrinsics.checkNotNullParameter(abortPolicy, "rejectedExecutionHandler");
            Intrinsics.checkNotNullParameter(str, "threadName");
            return new ThreadPoolExecutor(i, 1, 30L, timeUnit, arrayBlockingQueue, new ThreadFactory() { // from class: com.contentsquare.android.sdk.v7$a$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return C0341v7.a.a(str, runnable);
                }
            }, abortPolicy);
        }

        public static final Thread a(String str, Runnable runnable) {
            Intrinsics.checkNotNullParameter(str, "$threadName");
            Intrinsics.checkNotNullParameter(runnable, "task");
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName(str);
            return thread;
        }
    }

    public C0341v7(int i) {
        a aVar = new a();
        Intrinsics.checkNotNullParameter(aVar, "threadPoolExecutorProvider");
        this.b = new Logger("ThreadPool");
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(60, true);
        int i2 = i != 0 ? 1 : 0;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor.AbortPolicy abortPolicy = (i == 0 || i != 1) ? new ThreadPoolExecutor.AbortPolicy() : new ThreadPoolExecutor.AbortPolicy();
        this.a = aVar.a(i2, timeUnit, arrayBlockingQueue, abortPolicy, i != 0 ? i != 1 ? "cs" : "cs-cpu" : "cs-io");
    }
}
