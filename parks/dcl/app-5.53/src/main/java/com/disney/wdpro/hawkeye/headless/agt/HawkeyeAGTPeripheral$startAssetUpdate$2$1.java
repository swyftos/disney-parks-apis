package com.disney.wdpro.hawkeye.headless.agt;

import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$2$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {748, 749}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeAGTPeripheral$startAssetUpdate$2$1 extends SuspendLambda implements Function2<HawkeyeAssetOTAHandler.AssetOTAStage, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HawkeyeAGTPeripheral this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeAGTPeripheral$startAssetUpdate$2$1(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super HawkeyeAGTPeripheral$startAssetUpdate$2$1> continuation) {
        super(2, continuation);
        this.this$0 = hawkeyeAGTPeripheral;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HawkeyeAGTPeripheral$startAssetUpdate$2$1 hawkeyeAGTPeripheral$startAssetUpdate$2$1 = new HawkeyeAGTPeripheral$startAssetUpdate$2$1(this.this$0, continuation);
        hawkeyeAGTPeripheral$startAssetUpdate$2$1.L$0 = obj;
        return hawkeyeAGTPeripheral$startAssetUpdate$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(HawkeyeAssetOTAHandler.AssetOTAStage assetOTAStage, Continuation<? super Unit> continuation) {
        return ((HawkeyeAGTPeripheral$startAssetUpdate$2$1) create(assetOTAStage, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r1.emit(r2, r4) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (r1.emit(r3, r4) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HawkeyeAssetOTAHandler.AssetOTAStage assetOTAStage = (HawkeyeAssetOTAHandler.AssetOTAStage) this.L$0;
            if (assetOTAStage instanceof HawkeyeAssetOTAHandler.AssetOTAStage.Done) {
                MutableStateFlow mutableStateFlow = this.this$0._assetOtaState;
                HawkeyeAssetOTAState.Finished finished = new HawkeyeAssetOTAState.Finished(((HawkeyeAssetOTAHandler.AssetOTAStage.Done) assetOTAStage).getNewVersion());
                this.label = 1;
            } else if (assetOTAStage instanceof HawkeyeAssetOTAHandler.AssetOTAStage.Transmitting) {
                MutableStateFlow mutableStateFlow2 = this.this$0._assetOtaState;
                HawkeyeAssetOTAState.InProgress inProgress = new HawkeyeAssetOTAState.InProgress(((HawkeyeAssetOTAHandler.AssetOTAStage.Transmitting) assetOTAStage).getProgress());
                this.label = 2;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
