package com.urbanairship.channel;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class ChannelAuthTokenProvider$fetchToken$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChannelAuthTokenProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelAuthTokenProvider$fetchToken$1(ChannelAuthTokenProvider channelAuthTokenProvider, Continuation continuation) {
        super(continuation);
        this.this$0 = channelAuthTokenProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objMo127fetchTokengIAlus = this.this$0.mo127fetchTokengIAlus(null, this);
        return objMo127fetchTokengIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo127fetchTokengIAlus : Result.m336boximpl(objMo127fetchTokengIAlus);
    }
}
