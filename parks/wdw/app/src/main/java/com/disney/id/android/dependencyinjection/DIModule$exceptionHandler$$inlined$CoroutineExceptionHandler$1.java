package com.disney.id.android.dependencyinjection;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/id/android/dependencyinjection/DIModule$exceptionHandler$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, C4Constants.LogDomain.DEFAULT, "exception", C4Constants.LogDomain.DEFAULT, "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 DIModule.kt\ncom/disney/id/android/dependencyinjection/DIModule\n*L\n1#1,49:1\n299#2,2:50\n*E\n"})
public final class DIModule$exceptionHandler$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements m0 {
    final /* synthetic */ Stumper $stumper$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DIModule$exceptionHandler$$inlined$CoroutineExceptionHandler$1(m0.b bVar, Stumper stumper) {
        super(bVar);
        this.$stumper$inlined = stumper;
    }

    public void handleException(CoroutineContext context, Throwable exception) {
        Stumper.e$default(this.$stumper$inlined, DIModule.COROUTINE_EXCEPTION, context + "\n" + ExceptionsKt.stackTraceToString(exception), null, null, 12, null);
    }
}
