package com.braze.coroutine;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.v1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements p0 {
    public static final f a = new f();
    public static com.braze.events.d b;
    public static final CoroutineContext c;

    static {
        e eVar = new e(m0.w0);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        c = v1.c(executorServiceNewSingleThreadExecutor).plus(eVar).plus(b3.b((f2) null, 1, (Object) null));
    }

    public final CoroutineContext getCoroutineContext() {
        return c;
    }
}
