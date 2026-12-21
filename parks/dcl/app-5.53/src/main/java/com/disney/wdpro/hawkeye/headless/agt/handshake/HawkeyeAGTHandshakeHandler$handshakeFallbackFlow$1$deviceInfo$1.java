package com.disney.wdpro.hawkeye.headless.agt.handshake;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeHandshakeInfo>, Object> {
    int label;
    final /* synthetic */ HawkeyeAGTHandshakeHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1(HawkeyeAGTHandshakeHandler hawkeyeAGTHandshakeHandler, Continuation<? super HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = hawkeyeAGTHandshakeHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeHandshakeInfo> continuation) {
        return ((HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1$deviceInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.handshakeRepository.getWithLast4OfVid(StringsKt.takeLast(this.this$0.peripheral.getDeviceName(), 4));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
