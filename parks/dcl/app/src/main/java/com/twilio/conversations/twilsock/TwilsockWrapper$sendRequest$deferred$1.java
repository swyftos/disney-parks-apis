package com.twilio.conversations.twilsock;

import com.twilio.twilsock.client.Twilsock;
import com.twilio.twilsock.util.HttpResponse;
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
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/twilio/twilsock/util/HttpResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.conversations.twilsock.TwilsockWrapper$sendRequest$deferred$1", f = "TwilsockWrapper.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
final class TwilsockWrapper$sendRequest$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HttpResponse>, Object> {
    final /* synthetic */ byte[] $request;
    final /* synthetic */ String $requestId;
    final /* synthetic */ long $timeoutDuration;
    int label;
    final /* synthetic */ TwilsockWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TwilsockWrapper$sendRequest$deferred$1(TwilsockWrapper twilsockWrapper, String str, long j, byte[] bArr, Continuation<? super TwilsockWrapper$sendRequest$deferred$1> continuation) {
        super(2, continuation);
        this.this$0 = twilsockWrapper;
        this.$requestId = str;
        this.$timeoutDuration = j;
        this.$request = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TwilsockWrapper$sendRequest$deferred$1(this.this$0, this.$requestId, this.$timeoutDuration, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HttpResponse> continuation) {
        return ((TwilsockWrapper$sendRequest$deferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Twilsock twilsock = this.this$0.getTwilsock();
        String str = this.$requestId;
        long j = this.$timeoutDuration;
        byte[] bArr = this.$request;
        this.label = 1;
        Object objMo7096sendRequestdWUq8MI = twilsock.mo7096sendRequestdWUq8MI(str, j, bArr, this);
        return objMo7096sendRequestdWUq8MI == coroutine_suspended ? coroutine_suspended : objMo7096sendRequestdWUq8MI;
    }
}
