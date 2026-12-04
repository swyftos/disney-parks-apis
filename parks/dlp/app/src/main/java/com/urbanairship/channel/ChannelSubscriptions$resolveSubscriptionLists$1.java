package com.urbanairship.channel;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
final class ChannelSubscriptions$resolveSubscriptionLists$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChannelSubscriptions this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelSubscriptions$resolveSubscriptionLists$1(ChannelSubscriptions channelSubscriptions, Continuation continuation) {
        super(continuation);
        this.this$0 = channelSubscriptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objM8resolveSubscriptionListsgIAlus = this.this$0.m8resolveSubscriptionListsgIAlus(null, this);
        return objM8resolveSubscriptionListsgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8resolveSubscriptionListsgIAlus : Result.m215boximpl(objM8resolveSubscriptionListsgIAlus);
    }
}
