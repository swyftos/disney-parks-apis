package com.urbanairship.automation.engine;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class AutomationPreparer$evaluateExperiments$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutomationPreparer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutomationPreparer$evaluateExperiments$1(AutomationPreparer automationPreparer, Continuation continuation) {
        super(continuation);
        this.this$0 = automationPreparer;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM382evaluateExperiments0E7RQCE = this.this$0.m382evaluateExperiments0E7RQCE(null, null, this);
        return objM382evaluateExperiments0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM382evaluateExperiments0E7RQCE : Result.box-impl(objM382evaluateExperiments0E7RQCE);
    }
}
