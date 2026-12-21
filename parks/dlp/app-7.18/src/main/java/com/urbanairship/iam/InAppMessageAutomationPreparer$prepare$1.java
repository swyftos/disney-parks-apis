package com.urbanairship.iam;

import com.urbanairship.automation.engine.PreparedScheduleInfo;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class InAppMessageAutomationPreparer$prepare$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InAppMessageAutomationPreparer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppMessageAutomationPreparer$prepare$1(InAppMessageAutomationPreparer inAppMessageAutomationPreparer, Continuation continuation) {
        super(continuation);
        this.this$0 = inAppMessageAutomationPreparer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objM169prepare0E7RQCE = this.this$0.m169prepare0E7RQCE((InAppMessage) null, (PreparedScheduleInfo) null, (Continuation<? super Result<PreparedInAppMessageData>>) this);
        return objM169prepare0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM169prepare0E7RQCE : Result.m336boximpl(objM169prepare0E7RQCE);
    }
}
