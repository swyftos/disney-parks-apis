package com.twilio.conversations.twilsock;

import com.twilio.twilsock.client.Twilsock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TwilsockWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.conversations.twilsock.TwilsockWrapper$updateToken$deferred$1", f = "TwilsockWrapper.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
final class TwilsockWrapper$updateToken$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $newToken;
    int label;
    final /* synthetic */ TwilsockWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TwilsockWrapper$updateToken$deferred$1(TwilsockWrapper twilsockWrapper, String str, Continuation<? super TwilsockWrapper$updateToken$deferred$1> continuation) {
        super(2, continuation);
        this.this$0 = twilsockWrapper;
        this.$newToken = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TwilsockWrapper$updateToken$deferred$1(this.this$0, this.$newToken, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Twilsock twilsock = this.this$0.getTwilsock();
            String str = this.$newToken;
            this.label = 1;
            if (twilsock.updateToken(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
