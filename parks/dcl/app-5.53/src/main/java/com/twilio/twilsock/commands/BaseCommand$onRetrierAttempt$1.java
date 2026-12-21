package com.twilio.twilsock.commands;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: BaseCommand.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.twilsock.commands.BaseCommand", f = "BaseCommand.kt", i = {0, 1}, l = {94, 97}, m = "onRetrierAttempt-gIAlu-s", n = {"this", "t"}, s = {"L$0", "L$0"})
final class BaseCommand$onRetrierAttempt$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseCommand<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseCommand$onRetrierAttempt$1(BaseCommand<T> baseCommand, Continuation<? super BaseCommand$onRetrierAttempt$1> continuation) {
        super(continuation);
        this.this$0 = baseCommand;
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM2335onRetrierAttemptgIAlus = this.this$0.m2335onRetrierAttemptgIAlus(null, this);
        return objM2335onRetrierAttemptgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM2335onRetrierAttemptgIAlus : Result.box-impl(objM2335onRetrierAttemptgIAlus);
    }
}
