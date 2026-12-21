package com.braze.coroutine;

import Ca.i;
import Xa.C2071r0;
import Xa.L;
import Xa.S0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f23806a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static com.braze.events.d f23807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f23808c;

    static {
        e eVar = new e(CoroutineExceptionHandler.INSTANCE);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C4448t.e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f23808c = C2071r0.c(executorServiceNewSingleThreadExecutor).plus(eVar).plus(S0.b(null, 1, null));
    }

    @Override // Xa.L
    public final i getCoroutineContext() {
        return f23808c;
    }
}
