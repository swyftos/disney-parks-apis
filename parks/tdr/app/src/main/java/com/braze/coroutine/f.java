package com.braze.coroutine;

import Ca.i;
import Xa.J;
import Xa.Q0;
import Xa.p0;
import Xa.w0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.t;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f14328a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static com.braze.events.d f14329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f14330c;

    static {
        e eVar = new e(CoroutineExceptionHandler.h0);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        t.e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f14330c = p0.c(executorServiceNewSingleThreadExecutor).plus(eVar).plus(Q0.b((w0) null, 1, (Object) null));
    }

    public final i getCoroutineContext() {
        return f14330c;
    }
}
