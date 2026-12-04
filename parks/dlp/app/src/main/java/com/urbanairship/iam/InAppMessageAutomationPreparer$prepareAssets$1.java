package com.urbanairship.iam;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
final class InAppMessageAutomationPreparer$prepareAssets$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InAppMessageAutomationPreparer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppMessageAutomationPreparer$prepareAssets$1(InAppMessageAutomationPreparer inAppMessageAutomationPreparer, Continuation continuation) {
        super(continuation);
        this.this$0 = inAppMessageAutomationPreparer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objM47prepareAssetsBWLJW6A = this.this$0.m47prepareAssetsBWLJW6A(null, null, false, this);
        return objM47prepareAssetsBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM47prepareAssetsBWLJW6A : Result.m215boximpl(objM47prepareAssetsBWLJW6A);
    }
}
