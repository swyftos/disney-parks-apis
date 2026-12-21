package com.twilio.twilsock.commands;

import com.twilio.twilsock.client.Twilsock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseCommand.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* synthetic */ class BaseCommand$execute$1$1$1 extends FunctionReferenceImpl implements Function1<Continuation<? super Result<? extends Unit>>, Object>, SuspendFunction {
    final /* synthetic */ Twilsock $twilsock;
    final /* synthetic */ BaseCommand<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseCommand$execute$1$1$1(BaseCommand<T> baseCommand, Twilsock twilsock) {
        super(1, Intrinsics.Kotlin.class, "retrierAttempt", "invokeSuspend$retrierAttempt(Lcom/twilio/twilsock/commands/BaseCommand;Lcom/twilio/twilsock/client/Twilsock;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.this$0 = baseCommand;
        this.$twilsock = twilsock;
    }

    /* JADX INFO: renamed from: invoke-IoAF18A, reason: not valid java name and merged with bridge method [inline-methods] */
    public final Object invoke(Continuation<? super Result<Unit>> continuation) throws Throwable {
        Object objInvokeSuspend$retrierAttempt = BaseCommand.AnonymousClass1.invokeSuspend$retrierAttempt(this.this$0, this.$twilsock, continuation);
        return objInvokeSuspend$retrierAttempt == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$retrierAttempt : Result.box-impl(objInvokeSuspend$retrierAttempt);
    }
}
