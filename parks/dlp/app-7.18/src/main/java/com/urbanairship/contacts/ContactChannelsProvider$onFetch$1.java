package com.urbanairship.contacts;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class ContactChannelsProvider$onFetch$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ContactChannelsProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContactChannelsProvider$onFetch$1(ContactChannelsProvider contactChannelsProvider, Continuation continuation) {
        super(continuation);
        this.this$0 = contactChannelsProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objMo131onFetchgIAlus = this.this$0.mo131onFetchgIAlus(null, this);
        return objMo131onFetchgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo131onFetchgIAlus : Result.m336boximpl(objMo131onFetchgIAlus);
    }
}
