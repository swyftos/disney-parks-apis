package com.twilio.util;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"shutdown", "", "Lkotlin/coroutines/CoroutineContext;", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class CoroutineContextKt {
    public static final void shutdown(CoroutineContext coroutineContext) throws IOException {
        Intrinsics.checkNotNullParameter(coroutineContext, "<this>");
        if (coroutineContext instanceof Closeable) {
            ((Closeable) coroutineContext).close();
            return;
        }
        if (coroutineContext instanceof ExecutorCoroutineDispatcher) {
            ((ExecutorCoroutineDispatcher) coroutineContext).close();
            return;
        }
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(coroutineContext), "coroutine context [" + coroutineContext + "] is not closeable", (Throwable) null, 2, (Object) null);
    }
}
