package com.twilio.util;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* JADX INFO: compiled from: CurrentThreadDispatcherAndroid.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"currentThreadDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class CurrentThreadDispatcherAndroidKt {
    public static final CoroutineDispatcher currentThreadDispatcher() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper == null ? Dispatchers.getMain() : HandlerDispatcherKt.from$default(new Handler(looperMyLooper), (String) null, 1, (Object) null);
    }
}
