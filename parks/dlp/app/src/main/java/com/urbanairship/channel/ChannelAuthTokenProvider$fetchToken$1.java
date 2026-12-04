package com.urbanairship.channel;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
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
        Object objMo6fetchTokengIAlus = this.this$0.mo6fetchTokengIAlus(null, this);
        return objMo6fetchTokengIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo6fetchTokengIAlus : Result.m215boximpl(objMo6fetchTokengIAlus);
    }
}
