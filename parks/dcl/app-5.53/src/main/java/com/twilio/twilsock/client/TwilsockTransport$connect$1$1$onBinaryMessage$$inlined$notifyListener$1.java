package com.twilio.twilsock.client;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TwilsockTransport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/twilio/twilsock/client/TwilsockTransport$notifyListener$1"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.twilsock.client.TwilsockTransport$connect$1$1$onBinaryMessage$$inlined$notifyListener$1", f = "TwilsockTransport.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTwilsockTransport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilsockTransport.kt\ncom/twilio/twilsock/client/TwilsockTransport$notifyListener$1\n+ 2 TwilsockTransport.kt\ncom/twilio/twilsock/client/TwilsockTransport$connect$1$1\n*L\n1#1,166:1\n99#2:167\n*E\n"})
public final class TwilsockTransport$connect$1$1$onBinaryMessage$$inlined$notifyListener$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ byte[] $binary$inlined;
    int label;
    final /* synthetic */ TwilsockTransport this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwilsockTransport$connect$1$1$onBinaryMessage$$inlined$notifyListener$1(TwilsockTransport twilsockTransport, Continuation continuation, byte[] bArr) {
        super(2, continuation);
        this.this$0 = twilsockTransport;
        this.$binary$inlined = bArr;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TwilsockTransport$connect$1$1$onBinaryMessage$$inlined$notifyListener$1(this.this$0, continuation, this.$binary$inlined);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.listener.onMessageReceived(this.$binary$inlined);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
