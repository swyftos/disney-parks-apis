package com.twilio.twilsock.commands;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: BaseCommand.kt */
/* JADX INFO: loaded from: classes6.dex */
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7119onRetrierAttemptgIAlus = this.this$0.m7119onRetrierAttemptgIAlus(null, this);
        return objM7119onRetrierAttemptgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7119onRetrierAttemptgIAlus : Result.m7410boximpl(objM7119onRetrierAttemptgIAlus);
    }
}
