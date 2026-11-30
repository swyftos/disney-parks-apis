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
@DebugMetadata(c = "com.twilio.twilsock.commands.BaseCommand$execute$1", f = "BaseCommand.kt", i = {}, l = {73}, m = "invokeSuspend$retrierAttempt", n = {}, s = {})
final class BaseCommand$execute$1$retrierAttempt$1<T> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    BaseCommand$execute$1$retrierAttempt$1(Continuation<? super BaseCommand$execute$1$retrierAttempt$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objInvokeSuspend$retrierAttempt = BaseCommand.AnonymousClass1.invokeSuspend$retrierAttempt(null, null, this);
        return objInvokeSuspend$retrierAttempt == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$retrierAttempt : Result.m7410boximpl(objInvokeSuspend$retrierAttempt);
    }
}
