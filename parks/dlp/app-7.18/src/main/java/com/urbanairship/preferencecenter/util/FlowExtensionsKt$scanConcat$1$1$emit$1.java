package com.urbanairship.preferencecenter.util;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class FlowExtensionsKt$scanConcat$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowExtensionsKt.AnonymousClass1.C00701 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowExtensionsKt$scanConcat$1$1$emit$1(FlowExtensionsKt.AnonymousClass1.C00701 c00701, Continuation continuation) {
        super(continuation);
        this.this$0 = c00701;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
