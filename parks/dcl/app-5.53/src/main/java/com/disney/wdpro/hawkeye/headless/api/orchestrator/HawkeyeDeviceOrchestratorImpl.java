package com.disney.wdpro.hawkeye.headless.api.orchestrator;

import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.agt.model.DeviceOperatingStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetUpdateConfig;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHubImpl;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDeviceId;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDeviceKt;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionManagerConfig;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.OrchestratorConnectionManagerImpl;
import com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeUpdateTokenStateForMbpUseCase;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: HawkeyeDeviceOrchestrator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0015J\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0011J!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ)\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J1\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0096@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\b+\u0010\u0011J!\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0004\b,\u0010\u001eJ!\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0004\b-\u0010\u001eJ!\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010.\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0004\b/\u0010\u001eJ\u0013\u00100\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\b0\u0010\u0011J\u0013\u00101\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0004\b1\u0010\u0011J\u0019\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b2\u0010\u0011R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u00103R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108R\u001a\u00109\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00170=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020G0F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006K"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestrator;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "device", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "peripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "agtLogger", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;", "deviceStateDao", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;)V", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "getBatteryStatus", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "creatorScope", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHubImpl;", "initializeObservers", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscriberScope", "", "registerSubscriberForHub", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "getDeviceStatus", "", "enabled", "setHapticFeedbackEnabled", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInParkExperiencedEnabled", "viewModelScope", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "assetUpdateConfig", "startAssetOta", "(Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "version", "", "firmwareFile", "updateFirmware", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recycle", "setGestureAccessibility", "setReducedBrightness", "disable", "disableLeds", "disconnectDevice", "isDeviceConnected", "connect", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "getPeripheral", "()Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "Lkotlinx/coroutines/CoroutineScope;", "hub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHubImpl;", "getHub", "()Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHubImpl;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "connectionState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/OrchestratorConnectionManagerImpl;", "connectionManagerImpl", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/OrchestratorConnectionManagerImpl;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeUpdateTokenStateForMbpUseCase;", "updateTokenStateForMbp", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeUpdateTokenStateForMbpUseCase;", "Lkotlinx/coroutines/flow/StateFlow;", "", "getSubscriberCount", "()Lkotlinx/coroutines/flow/StateFlow;", "subscriberCount", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeDeviceOrchestratorImpl implements HawkeyeDeviceOrchestrator {
    private final HawkeyeAGTLogger agtLogger;
    private final OrchestratorConnectionManagerImpl connectionManagerImpl;
    private final MutableSharedFlow<Unit> connectionState;
    private final CoroutineScope coroutineScope;
    private HawkeyeDevice device;
    private final MagicBandPlusHubImpl hub;
    private final HawkeyeAGTPeripheral peripheral;
    private final HawkeyeUpdateTokenStateForMbpUseCase updateTokenStateForMbp;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$getBatteryStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeDeviceOrchestrator.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl", f = "HawkeyeDeviceOrchestrator.kt", i = {0, 1}, l = {138, 142}, m = "getBatteryStatus", n = {"this", "result"}, s = {"L$0", "L$0"})
    static final class C00501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00501(Continuation<? super C00501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeDeviceOrchestratorImpl.this.getBatteryStatus(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$recycle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeDeviceOrchestrator.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl", f = "HawkeyeDeviceOrchestrator.kt", i = {0}, l = {251}, m = "recycle", n = {"this"}, s = {"L$0"})
    static final class C00511 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00511(Continuation<? super C00511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeDeviceOrchestratorImpl.this.recycle(this);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public HawkeyeDeviceOrchestratorImpl(HawkeyeDevice device, HawkeyeAGTPeripheral peripheral, HawkeyeAGTLogger agtLogger, CoroutineScope coroutineScope, HawkeyeDeviceStateDao deviceStateDao) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(peripheral, "peripheral");
        Intrinsics.checkNotNullParameter(agtLogger, "agtLogger");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(deviceStateDao, "deviceStateDao");
        this.device = device;
        this.peripheral = peripheral;
        this.agtLogger = agtLogger;
        this.coroutineScope = coroutineScope;
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 6, (Object) null);
        this.connectionState = mutableSharedFlowMutableSharedFlow$default;
        this.connectionManagerImpl = new OrchestratorConnectionManagerImpl(new ConnectionManagerConfig(0L, 1, null), FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default));
        this.updateTokenStateForMbp = new HawkeyeUpdateTokenStateForMbpUseCase(deviceStateDao);
        String vid = getPeripheral().getVid();
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        HawkeyeDeviceId hawkeyeDeviceId = new HawkeyeDeviceId(uuidRandomUUID, vid);
        SharedFlow<BleGattConnectionState> connectionState = getPeripheral().getConnectionState();
        this.hub = new MagicBandPlusHubImpl(getPeripheral().getSharedGestureFlow(), getPeripheral().getBondStatus(), connectionState, getPeripheral().getHandshakeStage(), getPeripheral().getAssetOtaState(), getPeripheral().getFirmwareOtaProgress(), hawkeyeDeviceId);
        FlowKt.launchIn(FlowKt.onEach(getPeripheral().getOperatingStatus(), new AnonymousClass1(null)), coroutineScope);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public HawkeyeAGTPeripheral getPeripheral() {
        return this.peripheral;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public MagicBandPlusHubImpl getHub() {
        return this.hub;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public StateFlow<Integer> getSubscriberCount() {
        return this.connectionState.getSubscriptionCount();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeDeviceOrchestrator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/model/DeviceOperatingStatus;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$1", f = "HawkeyeDeviceOrchestrator.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<DeviceOperatingStatus, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HawkeyeDeviceOrchestratorImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DeviceOperatingStatus deviceOperatingStatus, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(deviceOperatingStatus, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (((DeviceOperatingStatus) this.L$0) == DeviceOperatingStatus.READY_FOR_OPERATION) {
                    HawkeyeUpdateTokenStateForMbpUseCase hawkeyeUpdateTokenStateForMbpUseCase = HawkeyeDeviceOrchestratorImpl.this.updateTokenStateForMbp;
                    HawkeyeAGTPeripheral peripheral = HawkeyeDeviceOrchestratorImpl.this.getPeripheral();
                    this.label = 1;
                    anonymousClass1 = this;
                    obj = HawkeyeUpdateTokenStateForMbpUseCase.invoke$default(hawkeyeUpdateTokenStateForMbpUseCase, peripheral, null, anonymousClass1, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            anonymousClass1 = this;
            HawkeyeResult hawkeyeResult = (HawkeyeResult) obj;
            HawkeyeDeviceOrchestratorImpl hawkeyeDeviceOrchestratorImpl = HawkeyeDeviceOrchestratorImpl.this;
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                hawkeyeDeviceOrchestratorImpl.agtLogger.log(new HawkeyeAGTLogEvent.TokenInformationUpdateEvent(((HawkeyeResult.Failure) hawkeyeResult).getException().getMessage()));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object getBatteryStatus(Continuation<? super HawkeyeResult<HawkeyePeripheralBatteryStatus>> continuation) throws NoWhenBranchMatchedException {
        C00501 c00501;
        if (continuation instanceof C00501) {
            c00501 = (C00501) continuation;
            int i = c00501.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00501.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00501 = new C00501(continuation);
            }
        } else {
            c00501 = new C00501(continuation);
        }
        Object deviceBatteryStatus = c00501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00501.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(deviceBatteryStatus);
            HawkeyeAGTPeripheral peripheral = getPeripheral();
            c00501.L$0 = this;
            c00501.label = 1;
            deviceBatteryStatus = peripheral.getDeviceBatteryStatus(c00501);
            if (deviceBatteryStatus != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) c00501.L$0;
            ResultKt.throwOnFailure(deviceBatteryStatus);
            return hawkeyeResult;
        }
        this = (HawkeyeDeviceOrchestratorImpl) c00501.L$0;
        ResultKt.throwOnFailure(deviceBatteryStatus);
        HawkeyeResult hawkeyeResult2 = (HawkeyeResult) deviceBatteryStatus;
        if (hawkeyeResult2 instanceof HawkeyeResult.Success) {
            HawkeyeDevice hawkeyeDevice = this.device;
            this.device = HawkeyeDevice.copy$default(hawkeyeDevice, null, null, HawkeyeDeviceKt.updateBatteryStatus(hawkeyeDevice, (HawkeyePeripheralBatteryStatus) ((HawkeyeResult.Success) hawkeyeResult2).getData()), null, null, 27, null);
            MagicBandPlusHubImpl hub = this.getHub();
            HawkeyeDevice hawkeyeDevice2 = this.device;
            c00501.L$0 = hawkeyeResult2;
            c00501.label = 2;
            return hub.emitDeviceUpdate$hawkeye_headless_api_release(hawkeyeDevice2, c00501) == coroutine_suspended ? coroutine_suspended : hawkeyeResult2;
        }
        if (hawkeyeResult2 instanceof HawkeyeResult.Failure) {
            return new HawkeyeResult.Failure(((HawkeyeResult.Failure) hawkeyeResult2).getException());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$initializeObservers$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeDeviceOrchestrator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "handshakeStage", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$initializeObservers$2", f = "HawkeyeDeviceOrchestrator.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<HandshakeStage, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = HawkeyeDeviceOrchestratorImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(HandshakeStage handshakeStage, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(handshakeStage, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HandshakeStage handshakeStage = (HandshakeStage) this.L$0;
                HawkeyeDeviceOrchestratorImpl hawkeyeDeviceOrchestratorImpl = HawkeyeDeviceOrchestratorImpl.this;
                hawkeyeDeviceOrchestratorImpl.device = HawkeyeDevice.copy$default(hawkeyeDeviceOrchestratorImpl.device, null, null, null, HawkeyeDeviceKt.updateHandShakeStage(HawkeyeDeviceOrchestratorImpl.this.device, handshakeStage), null, 23, null);
                MagicBandPlusHubImpl hub = HawkeyeDeviceOrchestratorImpl.this.getHub();
                HawkeyeDevice hawkeyeDevice = HawkeyeDeviceOrchestratorImpl.this.device;
                this.label = 1;
                if (hub.emitDeviceUpdate$hawkeye_headless_api_release(hawkeyeDevice, this) == coroutine_suspended) {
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

    public Object initializeObservers(CoroutineScope coroutineScope, Continuation<? super MagicBandPlusHubImpl> continuation) {
        FlowKt.launchIn(FlowKt.onEach(getHub().getHandshakeStage(), new AnonymousClass2(null)), coroutineScope);
        return getHub();
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object registerSubscriberForHub(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        this.connectionManagerImpl.subscribe(coroutineScope);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object getDeviceStatus(Continuation<? super HawkeyeResult<HawkeyePeripheralDeviceStatus>> continuation) {
        return getPeripheral().getDeviceStatus(continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object setHapticFeedbackEnabled(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return getPeripheral().setHapticFeedbackStatus(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object setInParkExperiencedEnabled(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return getPeripheral().setInParkExperiencesStatus(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object startAssetOta(CoroutineScope coroutineScope, HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return getPeripheral().startAssetUpdate(coroutineScope, hawkeyeAGTAssetUpdateConfig, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object updateFirmware(CoroutineScope coroutineScope, String str, byte[] bArr, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return getPeripheral().sendFirmwareOTAUpdate(coroutineScope, str, bArr, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object recycle(Continuation<? super Unit> continuation) {
        C00511 c00511;
        if (continuation instanceof C00511) {
            c00511 = (C00511) continuation;
            int i = c00511.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00511.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00511 = new C00511(continuation);
            }
        } else {
            c00511 = new C00511(continuation);
        }
        Object obj = c00511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00511.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            HawkeyeAGTPeripheral peripheral = getPeripheral();
            c00511.L$0 = this;
            c00511.label = 1;
            if (peripheral.recycle(c00511) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (HawkeyeDeviceOrchestratorImpl) c00511.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CoroutineScopeKt.cancel$default(this.coroutineScope, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object setGestureAccessibility(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return getPeripheral().setGestureAccessibility(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object setReducedBrightness(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return getPeripheral().setReduceBrightness(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object disableLeds(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return getPeripheral().setDisableLeds(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object disconnectDevice(Continuation<? super Unit> continuation) {
        Object objDisconnect = getPeripheral().disconnect(continuation);
        return objDisconnect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDisconnect : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object isDeviceConnected(Continuation<? super Boolean> continuation) {
        return getPeripheral().isPeripheralConnected(continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestrator
    public Object connect(Continuation<? super HawkeyeResult<Unit>> continuation) {
        return getPeripheral().connect(continuation);
    }
}
