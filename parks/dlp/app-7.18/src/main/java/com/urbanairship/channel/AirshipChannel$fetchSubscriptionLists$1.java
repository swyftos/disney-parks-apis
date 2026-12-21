package com.urbanairship.channel;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class AirshipChannel$fetchSubscriptionLists$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AirshipChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AirshipChannel$fetchSubscriptionLists$1(AirshipChannel airshipChannel, Continuation continuation) {
        super(continuation);
        this.this$0 = airshipChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objM122fetchSubscriptionListsIoAF18A$suspendImpl = AirshipChannel.m122fetchSubscriptionListsIoAF18A$suspendImpl(this.this$0, this);
        return objM122fetchSubscriptionListsIoAF18A$suspendImpl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM122fetchSubscriptionListsIoAF18A$suspendImpl : Result.m336boximpl(objM122fetchSubscriptionListsIoAF18A$suspendImpl);
    }
}
