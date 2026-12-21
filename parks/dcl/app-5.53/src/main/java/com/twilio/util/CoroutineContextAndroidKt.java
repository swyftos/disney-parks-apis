package com.twilio.util;

import android.os.Process;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: compiled from: CoroutineContextAndroid.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\b"}, d2 = {"newSingleThreadCoroutineContext", "Lkotlinx/coroutines/CoroutineDispatcher;", "name", "", "setThreadPriority", "", "priority", "", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class CoroutineContextAndroidKt {
    public static final CoroutineDispatcher newSingleThreadCoroutineContext(final String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.twilio.util.CoroutineContextAndroidKt$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return CoroutineContextAndroidKt.newSingleThreadCoroutineContext$lambda$2(str, runnable);
            }
        });
        Intrinsics.checkNotNull(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        return ExecutorsKt.from(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread newSingleThreadCoroutineContext$lambda$2(String str, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(str, "$name");
        Thread thread = new Thread(new Runnable() { // from class: com.twilio.util.CoroutineContextAndroidKt$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CoroutineContextAndroidKt.newSingleThreadCoroutineContext$lambda$2$lambda$0(runnable);
            }
        }, str);
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void newSingleThreadCoroutineContext$lambda$2$lambda$0(Runnable runnable) {
        setThreadPriority(-1);
        runnable.run();
    }

    private static final void setThreadPriority(int i) {
        try {
            Process.setThreadPriority(i);
        } catch (Throwable th) {
            TwilioLogger.INSTANCE.getLogger("setThreadPriority").w("Exception in Process.setThreadPriority(" + i + ')', th);
        }
    }
}
