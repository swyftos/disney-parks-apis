package com.urbanairship.contacts;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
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
        Object objMo10onFetchgIAlus = this.this$0.mo10onFetchgIAlus(null, this);
        return objMo10onFetchgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo10onFetchgIAlus : Result.m215boximpl(objMo10onFetchgIAlus);
    }
}
