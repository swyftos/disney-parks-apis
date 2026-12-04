package com.urbanairship.automation.limits;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class FrequencyLimitManager$getFrequencyChecker$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FrequencyLimitManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FrequencyLimitManager$getFrequencyChecker$1(FrequencyLimitManager frequencyLimitManager, Continuation continuation) {
        super(continuation);
        this.this$0 = frequencyLimitManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM413getFrequencyCheckergIAlus = this.this$0.m413getFrequencyCheckergIAlus(null, this);
        return objM413getFrequencyCheckergIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM413getFrequencyCheckergIAlus : Result.box-impl(objM413getFrequencyCheckergIAlus);
    }
}
