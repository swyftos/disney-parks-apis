package com.disney.wdpro.hawkeye.headless.agt.ota.firmware;

import com.disney.wdpro.hawkeye.headless.agt.control.HawkeyeAGTControlResponse;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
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

/* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$UpdateSegmentCommandResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
@Instrumented
final class HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeAGTControlResponse.UpdateSegmentCommandResponse>, Object> {
    int label;
    final /* synthetic */ HawkeyeFirmwareOTAOperationHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1(HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler, Continuation<? super HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = hawkeyeFirmwareOTAOperationHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeAGTControlResponse.UpdateSegmentCommandResponse> continuation) {
        return ((HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LogInstrumentation.d("OTA:HANDLER", "Waiting for the segment update");
            Channel channel = this.this$0.controlRxChannel;
            this.label = 1;
            obj = channel.receive(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (obj instanceof HawkeyeAGTControlResponse.UpdateSegmentCommandResponse) {
            return (HawkeyeAGTControlResponse.UpdateSegmentCommandResponse) obj;
        }
        return null;
    }
}
