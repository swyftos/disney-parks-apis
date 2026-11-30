package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.f2;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$1$1", f = "TelemetryEventQueue.kt", i = {0}, l = {107}, m = "emit", n = {"job"}, s = {"L$0"})
final class TelemetryEventQueue$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TelemetryEventQueue.AnonymousClass1.C00201<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TelemetryEventQueue$1$1$emit$1(TelemetryEventQueue.AnonymousClass1.C00201<? super T> c00201, Continuation<? super TelemetryEventQueue$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c00201;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((f2) null, (Continuation<? super Unit>) this);
    }
}
