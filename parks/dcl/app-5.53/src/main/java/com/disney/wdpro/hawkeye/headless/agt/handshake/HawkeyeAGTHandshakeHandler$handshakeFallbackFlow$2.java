package com.disney.wdpro.hawkeye.headless.agt.handshake;

import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "it", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$2", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$2 extends SuspendLambda implements Function3<FlowCollector<? super Gadget>, Throwable, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HawkeyeAGTHandshakeHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$2(HawkeyeAGTHandshakeHandler hawkeyeAGTHandshakeHandler, Continuation<? super HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$2> continuation) {
        super(3, continuation);
        this.this$0 = hawkeyeAGTHandshakeHandler;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Gadget> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$2(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.logger.log(new HawkeyeAGTLogEvent.GadgetEvent("There was an issue when waiting for the handshake fallback"));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
