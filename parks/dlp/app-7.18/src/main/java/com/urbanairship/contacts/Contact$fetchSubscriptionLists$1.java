package com.urbanairship.contacts;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class Contact$fetchSubscriptionLists$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Contact this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Contact$fetchSubscriptionLists$1(Contact contact, Continuation continuation) {
        super(continuation);
        this.this$0 = contact;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objM133fetchSubscriptionListsIoAF18A$suspendImpl = Contact.m133fetchSubscriptionListsIoAF18A$suspendImpl(this.this$0, this);
        return objM133fetchSubscriptionListsIoAF18A$suspendImpl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM133fetchSubscriptionListsIoAF18A$suspendImpl : Result.m336boximpl(objM133fetchSubscriptionListsIoAF18A$suspendImpl);
    }
}
