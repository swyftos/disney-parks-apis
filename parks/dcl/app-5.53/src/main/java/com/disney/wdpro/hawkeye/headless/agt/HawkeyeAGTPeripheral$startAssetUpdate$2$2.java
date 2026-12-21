package com.disney.wdpro.hawkeye.headless.agt;

import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAGTAssetOTAException;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;", "throwable", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$2$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {756}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeAGTPeripheral$startAssetUpdate$2$2 extends SuspendLambda implements Function3<FlowCollector<? super HawkeyeAssetOTAHandler.AssetOTAStage>, Throwable, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HawkeyeAGTPeripheral this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeAGTPeripheral$startAssetUpdate$2$2(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super HawkeyeAGTPeripheral$startAssetUpdate$2$2> continuation) {
        super(3, continuation);
        this.this$0 = hawkeyeAGTPeripheral;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super HawkeyeAssetOTAHandler.AssetOTAStage> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        HawkeyeAGTPeripheral$startAssetUpdate$2$2 hawkeyeAGTPeripheral$startAssetUpdate$2$2 = new HawkeyeAGTPeripheral$startAssetUpdate$2$2(this.this$0, continuation);
        hawkeyeAGTPeripheral$startAssetUpdate$2$2.L$0 = th;
        return hawkeyeAGTPeripheral$startAssetUpdate$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            this.this$0.logger.log(new HawkeyeAGTLogEvent.AssetEvent("An error in the ota was found " + th.getMessage()));
            MutableStateFlow mutableStateFlow = this.this$0._assetOtaState;
            HawkeyeAssetOTAState.Failed failed = new HawkeyeAssetOTAState.Failed(new HawkeyeAGTAssetOTAException(th));
            this.label = 1;
            if (mutableStateFlow.emit(failed, this) == coroutine_suspended) {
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
