package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.agt.model.DeviceOperatingStatus;
import com.disney.wdpro.hawkeye.headless.ble.BondState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessObserver;", "", "agtLogger", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "(Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;)V", "observe", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessData;", "agtPeripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "(Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class DeviceReadinessObserver {
    private final HawkeyeAGTLogger agtLogger;

    public DeviceReadinessObserver(HawkeyeAGTLogger agtLogger) {
        Intrinsics.checkNotNullParameter(agtLogger, "agtLogger");
        this.agtLogger = agtLogger;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionData;", "connectionState", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "bondState", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$2", f = "ConnectionRetryStrategies.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<BleGattConnectionState, BondState, Continuation<? super ConnectionData>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(BleGattConnectionState bleGattConnectionState, BondState bondState, Continuation<? super ConnectionData> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = bleGattConnectionState;
            anonymousClass2.L$1 = bondState;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new ConnectionData((BondState) this.L$1, (BleGattConnectionState) this.L$0);
        }
    }

    public final Object observe(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super DeviceReadinessData> continuation) {
        return FlowKt.firstOrNull(FlowKt.flowCombine(FlowKt.flowCombine(hawkeyeAGTPeripheral.getConnectionState(), hawkeyeAGTPeripheral.getBondStatus(), new AnonymousClass2(null)), hawkeyeAGTPeripheral.getOperatingStatus(), new AnonymousClass3(null)), new AnonymousClass4(null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$3, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessData;", "connectionData", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionData;", "operatingStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/model/DeviceOperatingStatus;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$3", f = "ConnectionRetryStrategies.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<ConnectionData, DeviceOperatingStatus, Continuation<? super DeviceReadinessData>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(ConnectionData connectionData, DeviceOperatingStatus deviceOperatingStatus, Continuation<? super DeviceReadinessData> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = connectionData;
            anonymousClass3.L$1 = deviceOperatingStatus;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new DeviceReadinessData((ConnectionData) this.L$0, (DeviceOperatingStatus) this.L$1);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$4, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionRetryStrategies.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/DeviceReadinessData;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$4", f = "ConnectionRetryStrategies.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<DeviceReadinessData, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = DeviceReadinessObserver.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DeviceReadinessData deviceReadinessData, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass4) create(deviceReadinessData, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceReadinessData deviceReadinessData = (DeviceReadinessData) this.L$0;
            BondState bondingState = deviceReadinessData.getConnectionData().getBondingState();
            BleGattConnectionState connectionState = deviceReadinessData.getConnectionData().getConnectionState();
            DeviceOperatingStatus operatingStatus = deviceReadinessData.getOperatingStatus();
            DeviceReadinessObserver.this.agtLogger.log(new HawkeyeAGTLogEvent.RetryStrategyEvent("Waiting for band to be ready, current state is: " + deviceReadinessData));
            return Boxing.boxBoolean(((connectionState instanceof BleGattConnectionState.Connected) && operatingStatus == DeviceOperatingStatus.READY_FOR_OPERATION) || ((connectionState instanceof BleGattConnectionState.Disconnected) && ((BleGattConnectionState.Disconnected) connectionState).getStatus() != null) || bondingState == BondState.BondingCancelled);
        }
    }
}
