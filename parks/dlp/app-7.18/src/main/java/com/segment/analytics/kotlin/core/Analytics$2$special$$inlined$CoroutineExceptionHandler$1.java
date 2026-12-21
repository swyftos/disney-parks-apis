package com.segment.analytics.kotlin.core;

import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", TCEventPropertiesNames.TCE_CONTEXT, "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 Analytics.kt\ncom/segment/analytics/kotlin/core/Analytics$2\n*L\n1#1,110:1\n97#2,7:111\n*E\n"})
public final class Analytics$2$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public Analytics$2$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    public void handleException(@NotNull CoroutineContext context, @NotNull final Throwable exception) {
        ErrorsKt.reportErrorWithMetrics(null, exception, "Caught Exception in Analytics Scope", Telemetry.INVOKE_ERROR_METRIC, ExceptionsKt.stackTraceToString(exception), new Function1() { // from class: com.segment.analytics.kotlin.core.Analytics$2$exceptionHandler$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Map map) {
                Intrinsics.checkNotNullParameter(map, "it");
                map.put(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, exception.toString());
                map.put("message", "Exception in Analytics Scope");
                String string = exception.getStackTrace()[0].toString();
                Intrinsics.checkNotNullExpressionValue(string, "t.stackTrace[0].toString()");
                map.put("caller", string);
            }
        });
    }
}
