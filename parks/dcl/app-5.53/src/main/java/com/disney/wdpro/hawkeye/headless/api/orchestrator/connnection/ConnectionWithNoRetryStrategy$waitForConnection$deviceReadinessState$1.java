package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessData;", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1", f = "ConnectionRetryStrategies.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
final class ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceReadinessData>, Object> {
    final /* synthetic */ HawkeyeAGTPeripheral $agtPeripheral;
    int label;
    final /* synthetic */ ConnectionWithNoRetryStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1(ConnectionWithNoRetryStrategy connectionWithNoRetryStrategy, HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1> continuation) {
        super(2, continuation);
        this.this$0 = connectionWithNoRetryStrategy;
        this.$agtPeripheral = hawkeyeAGTPeripheral;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1(this.this$0, this.$agtPeripheral, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeviceReadinessData> continuation) {
        return ((ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        DeviceReadinessObserver deviceReadinessObserver = this.this$0.deviceReadinessObserver;
        HawkeyeAGTPeripheral hawkeyeAGTPeripheral = this.$agtPeripheral;
        this.label = 1;
        Object objObserve = deviceReadinessObserver.observe(hawkeyeAGTPeripheral, this);
        return objObserve == coroutine_suspended ? coroutine_suspended : objObserve;
    }
}
