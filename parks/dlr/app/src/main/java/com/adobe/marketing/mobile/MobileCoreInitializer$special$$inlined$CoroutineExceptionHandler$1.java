package com.adobe.marketing.mobile;

import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m0;
import ld.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adobe/marketing/mobile/MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer\n*L\n1#1,110:1\n54#2,2:111\n*E\n"})
public final class MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements m0 {
    public MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1(m0.b bVar) {
        super(bVar);
    }

    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
        t.f("MobileCore", "MobileCoreInitializer", "Caught exception - " + exception.getMessage(), new Object[0]);
    }
}
