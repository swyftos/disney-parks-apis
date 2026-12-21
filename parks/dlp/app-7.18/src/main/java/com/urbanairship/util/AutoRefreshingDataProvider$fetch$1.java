package com.urbanairship.util;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class AutoRefreshingDataProvider$fetch$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoRefreshingDataProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutoRefreshingDataProvider$fetch$1(AutoRefreshingDataProvider autoRefreshingDataProvider, Continuation continuation) {
        super(continuation);
        this.this$0 = autoRefreshingDataProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objM244fetch0E7RQCE = this.this$0.m244fetch0E7RQCE(null, null, this);
        return objM244fetch0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM244fetch0E7RQCE : Result.m336boximpl(objM244fetch0E7RQCE);
    }
}
