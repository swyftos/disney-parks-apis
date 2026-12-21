package com.disney.wdpro.hawkeye.headless.agt.handshake;

import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3 extends SuspendLambda implements Function2<Gadget, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HawkeyeAGTHandshakeHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3(HawkeyeAGTHandshakeHandler hawkeyeAGTHandshakeHandler, Continuation<? super HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3> continuation) {
        super(2, continuation);
        this.this$0 = hawkeyeAGTHandshakeHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3 hawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3 = new HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3(this.this$0, continuation);
        hawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3.L$0 = obj;
        return hawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Gadget gadget, Continuation<? super Unit> continuation) {
        return ((HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3) create(gadget, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Gadget gadget = (Gadget) this.L$0;
            if (gadget != null && CoroutineScopeKt.isActive(this.this$0.scope)) {
                this.this$0._state.setValue(HandshakeStage.READY);
                this.this$0.getGadgetState$hawkeye_headless_agt_release().setValue(gadget);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
