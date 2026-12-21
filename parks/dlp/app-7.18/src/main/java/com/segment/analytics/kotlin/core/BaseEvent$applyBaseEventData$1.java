package com.segment.analytics.kotlin.core;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
final class BaseEvent$applyBaseEventData$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseEvent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseEvent$applyBaseEventData$1(BaseEvent baseEvent, Continuation continuation) {
        super(continuation);
        this.this$0 = baseEvent;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.applyBaseEventData$core(null, this);
    }
}
