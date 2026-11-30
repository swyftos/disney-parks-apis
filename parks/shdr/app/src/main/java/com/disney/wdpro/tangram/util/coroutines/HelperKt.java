package com.disney.wdpro.tangram.util.coroutines;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LOG_TAG", "", "DbDispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "getDbDispatcher", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "defaultExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "getDefaultExceptionHandler", "()Lkotlinx/coroutines/CoroutineExceptionHandler;", "tangramHandle", "", "", "tangramGlobalScope", "Lkotlinx/coroutines/CoroutineScope;", "getTangramGlobalScope", "()Lkotlinx/coroutines/CoroutineScope;", "tangram_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class HelperKt {
    private static final ExecutorCoroutineDispatcher DbDispatcher;
    public static final String LOG_TAG = "tangram_tag";
    private static final CoroutineExceptionHandler defaultExceptionHandler;
    private static final CoroutineScope tangramGlobalScope;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
        DbDispatcher = executorCoroutineDispatcherFrom;
        HelperKt$special$$inlined$CoroutineExceptionHandler$1 helperKt$special$$inlined$CoroutineExceptionHandler$1 = new HelperKt$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
        defaultExceptionHandler = helperKt$special$$inlined$CoroutineExceptionHandler$1;
        tangramGlobalScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(helperKt$special$$inlined$CoroutineExceptionHandler$1).plus(executorCoroutineDispatcherFrom).plus(new CoroutineName("tangram_global:")));
    }

    public static final ExecutorCoroutineDispatcher getDbDispatcher() {
        return DbDispatcher;
    }

    public static final CoroutineExceptionHandler getDefaultExceptionHandler() {
        return defaultExceptionHandler;
    }

    public static final CoroutineScope getTangramGlobalScope() {
        return tangramGlobalScope;
    }

    public static final void tangramHandle(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        th.printStackTrace();
    }
}
