package com.disney.wdpro.ma.support.core;

import com.coroutines.InMobileRootLogCallback;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Deprecated(message = "Please use the AppCoroutineScope found in :ma-kotlin-coroutines", replaceWith = @ReplaceWith(expression = "AppCoroutineScope.coroutineContext", imports = {"com.disney.wdpro.ma.coroutines.AppCoroutineScope"}))
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/core/AppCoroutineScope;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class AppCoroutineScope implements p0 {
    public static final AppCoroutineScope INSTANCE = new AppCoroutineScope();
    private static final CoroutineContext coroutineContext = g1.c().getImmediate().plus(b3.b((f2) null, 1, (Object) null));

    private AppCoroutineScope() {
    }

    public CoroutineContext getCoroutineContext() {
        return coroutineContext;
    }
}
