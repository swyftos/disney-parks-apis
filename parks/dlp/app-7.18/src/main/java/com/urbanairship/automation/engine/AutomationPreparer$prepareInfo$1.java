package com.urbanairship.automation.engine;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class AutomationPreparer$prepareInfo$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutomationPreparer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutomationPreparer$prepareInfo$1(AutomationPreparer automationPreparer, Continuation continuation) {
        super(continuation);
        this.this$0 = automationPreparer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        Object objM100prepareInfoyxL6bBk = this.this$0.m100prepareInfoyxL6bBk(null, null, null, null, this);
        return objM100prepareInfoyxL6bBk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM100prepareInfoyxL6bBk : Result.m336boximpl(objM100prepareInfoyxL6bBk);
    }
}
