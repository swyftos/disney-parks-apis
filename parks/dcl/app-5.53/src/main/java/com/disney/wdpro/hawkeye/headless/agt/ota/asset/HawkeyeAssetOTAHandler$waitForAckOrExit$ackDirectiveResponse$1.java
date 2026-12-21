package com.disney.wdpro.hawkeye.headless.agt.ota.asset;

import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1", f = "HawkeyeAssetOTAHandler.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeAGTDirectiveResponse>, Object> {
    int label;
    final /* synthetic */ HawkeyeAssetOTAHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1(HawkeyeAssetOTAHandler hawkeyeAssetOTAHandler, Continuation<? super HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = hawkeyeAssetOTAHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeAGTDirectiveResponse> continuation) {
        return ((HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Channel channel = this.this$0.alexaDirectiveResponsesChannel;
        this.label = 1;
        Object objReceive = channel.receive(this);
        return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
    }
}
