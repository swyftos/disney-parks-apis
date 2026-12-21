package com.disney.wdpro.hawkeye.headless.agt.handshake;

import com.disney.wdpro.hawkeye.headless.agt.AGTHandShakeStateMachine;
import com.disney.wdpro.hawkeye.headless.agt.AGTOperation;
import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtNonExtendedPayloadAssembler;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtNonExtendedPayloadPackager;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central;
import com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ)\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010%J)\u0010&\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010'\u001a\u00020(H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)J\u0006\u0010*\u001a\u00020\u001fJ!\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0086@ø\u0001\u0000¢\u0006\u0002\u00100J\u0019\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u00103J\u001b\u00104\u001a\u0004\u0018\u00010\u000f2\u0006\u00105\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0002\u00103R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u00066"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeAGTHandshakeHandler;", "", "logger", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "peripheral", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "payloadAssembler", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadAssembler;", "handshakeRepository", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;", "(Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadAssembler;Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "gadgetState", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadgetState$hawkeye_headless_agt_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "handshakeFallbackFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "handshakeStateMachine", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine;", "state", "getState", "()Lkotlinx/coroutines/flow/SharedFlow;", "timeSinceLastCharacteristicChangeInMillis", "", "Ljava/lang/Long;", "executeAlexaDirective", "", "desiredStage", "operation", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTOperation;", "directiveName", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "(Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;Lcom/disney/wdpro/hawkeye/headless/agt/AGTOperation;Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeControlCommand", "command", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Command;", "(Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;Lcom/disney/wdpro/hawkeye/headless/agt/AGTOperation;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initializeHandShakeFallback", "processNewPayload", "payload", "", "buffer", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "([BLcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetHandshakeHandlerStage", "stage", "(Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suspendUntilStage", "handshakeStage", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTHandshakeHandler {
    private final MutableStateFlow<HandshakeStage> _state;
    private final MutableStateFlow<Gadget> gadgetState;
    private final SharedFlow<Gadget> handshakeFallbackFlow;
    private final HawkeyeHandshakeInformationRepository handshakeRepository;
    private final AGTHandShakeStateMachine handshakeStateMachine;
    private final HawkeyeAGTLogger logger;
    private final BluetoothPeripheral peripheral;
    private final CoroutineScope scope;
    private final SharedFlow<HandshakeStage> state;
    private volatile Long timeSinceLastCharacteristicChangeInMillis;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$executeAlexaDirective$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 0, 0, 0}, l = {232, 234}, m = "executeAlexaDirective", n = {"this", "desiredStage", "operation", "directiveName"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeAGTHandshakeHandler.this.executeAlexaDirective(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$executeControlCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 0, 0, 0}, l = {221, 223}, m = "executeControlCommand", n = {"this", "desiredStage", "operation", "command"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C00281 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00281(Continuation<? super C00281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeAGTHandshakeHandler.this.executeControlCommand(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$processNewPayload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 1, 2, 3, 4, 4, 4, 5}, l = {123, 137, 151, 165, 188, 190}, m = "processNewPayload", n = {"this", "this", "this", "this", "this", "data", "operation", "this"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$2", "L$0"})
    static final class C00291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00291(Continuation<? super C00291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeAGTHandshakeHandler.this.processNewPayload(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$resetHandshakeHandlerStage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler", f = "HawkeyeAGTHandshakeHandler.kt", i = {0, 1}, l = {210, 211}, m = "resetHandshakeHandlerStage", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C00301 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00301(Continuation<? super C00301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeAGTHandshakeHandler.this.resetHandshakeHandlerStage(null, this);
        }
    }

    public HawkeyeAGTHandshakeHandler(HawkeyeAGTLogger logger, CoroutineScope scope, BluetoothPeripheral peripheral, HawkeyeAgtNonExtendedPayloadAssembler payloadAssembler, HawkeyeHandshakeInformationRepository handshakeRepository) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(peripheral, "peripheral");
        Intrinsics.checkNotNullParameter(payloadAssembler, "payloadAssembler");
        Intrinsics.checkNotNullParameter(handshakeRepository, "handshakeRepository");
        this.logger = logger;
        this.scope = scope;
        this.peripheral = peripheral;
        this.handshakeRepository = handshakeRepository;
        MutableStateFlow<HandshakeStage> MutableStateFlow = StateFlowKt.MutableStateFlow(HandshakeStage.EXPECTING_PV_PACKET);
        this._state = MutableStateFlow;
        this.state = FlowKt.asSharedFlow(MutableStateFlow);
        this.handshakeStateMachine = new AGTHandShakeStateMachine(MutableStateFlow, payloadAssembler);
        this.gadgetState = StateFlowKt.MutableStateFlow((Object) null);
        this.handshakeFallbackFlow = FlowKt.shareIn$default(FlowKt.onEach(FlowKt.catch(FlowKt.flow(new HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$1(this, null)), new HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$2(this, null)), new HawkeyeAGTHandshakeHandler$handshakeFallbackFlow$3(this, null)), scope, SharingStarted.Companion.getEagerly(), 0, 4, (Object) null);
    }

    public final SharedFlow<HandshakeStage> getState() {
        return this.state;
    }

    public final MutableStateFlow<Gadget> getGadgetState$hawkeye_headless_agt_release() {
        return this.gadgetState;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:47:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d1, code lost:
    
        if (executeControlCommand(r8, r9, r7, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0109, code lost:
    
        if (executeControlCommand(r8, r9, r7, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0149, code lost:
    
        if (executeControlCommand(r8, r9, r7, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0191, code lost:
    
        if (executeAlexaDirective(r8, r9, r7, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01fd, code lost:
    
        if (r6.sendCentralInformationCommand(r9, r7, r0) == r1) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processNewPayload(byte[] bArr, HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer, Continuation<? super Unit> continuation) throws InvalidProtocolBufferException, NoWhenBranchMatchedException {
        C00291 c00291;
        AGTHandShakeStateMachine.State state;
        HawkeyeAGTHandshakeHandler hawkeyeAGTHandshakeHandler;
        AGTOperation aGTOperation;
        if (continuation instanceof C00291) {
            c00291 = (C00291) continuation;
            int i = c00291.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00291.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00291 = new C00291(continuation);
            }
        } else {
            c00291 = new C00291(continuation);
        }
        Object objSuspendUntilStage = c00291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00291.label) {
            case 0:
                ResultKt.throwOnFailure(objSuspendUntilStage);
                HawkeyeResult<AGTHandShakeStateMachine.State> hawkeyeResultProcess$hawkeye_headless_agt_release = this.handshakeStateMachine.process$hawkeye_headless_agt_release(bArr, hawkeyeAgtResponseBuffer);
                if (hawkeyeResultProcess$hawkeye_headless_agt_release instanceof HawkeyeResult.Failure) {
                    this.logger.log(new HawkeyeAGTLogEvent.HandshakeEvent("Handshake payload processing failed " + ((HawkeyeResult.Failure) hawkeyeResultProcess$hawkeye_headless_agt_release).getException()));
                    this.peripheral.recycle();
                } else {
                    if (hawkeyeResultProcess$hawkeye_headless_agt_release instanceof HawkeyeResult.Success) {
                        HawkeyeAGTLogger hawkeyeAGTLogger = this.logger;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Changed Handshake state to ");
                        HawkeyeResult.Success success = (HawkeyeResult.Success) hawkeyeResultProcess$hawkeye_headless_agt_release;
                        sb.append(success.getData());
                        hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.HandshakeEvent(sb.toString()));
                        state = (AGTHandShakeStateMachine.State) success.getData();
                        if (state instanceof AGTHandShakeStateMachine.State.ProtocolVersion) {
                            HandshakeStage handshakeStage = HandshakeStage.EXPECTING_DEVICE_INFO_QUERY;
                            AGTHandShakeStateMachine.State.ProtocolVersion protocolVersion = (AGTHandShakeStateMachine.State.ProtocolVersion) state;
                            AGTOperation aGTOperation2 = new AGTOperation(new HawkeyeAgtNonExtendedPayloadPackager(new HawkeyeAgtNonExtendedPayloadPackager.PackagerConfig(protocolVersion.getMaxTransactionalSize(), protocolVersion.getMtu())), this.logger);
                            Accessories.Command command = Accessories.Command.GET_DEVICE_INFORMATION;
                            c00291.L$0 = this;
                            c00291.label = 1;
                        } else if (state instanceof AGTHandShakeStateMachine.State.DeviceInfo) {
                            HandshakeStage handshakeStage2 = HandshakeStage.EXPECTING_DEVICE_FEATURE_QUERY;
                            AGTHandShakeStateMachine.State.DeviceInfo deviceInfo = (AGTHandShakeStateMachine.State.DeviceInfo) state;
                            AGTOperation aGTOperation3 = new AGTOperation(new HawkeyeAgtNonExtendedPayloadPackager(new HawkeyeAgtNonExtendedPayloadPackager.PackagerConfig(deviceInfo.getProtocolVersion().getMaxTransactionalSize(), deviceInfo.getProtocolVersion().getMtu())), this.logger);
                            Accessories.Command command2 = Accessories.Command.GET_DEVICE_FEATURES;
                            c00291.L$0 = this;
                            c00291.label = 2;
                        } else if (state instanceof AGTHandShakeStateMachine.State.DeviceInfoWithFeatures) {
                            HandshakeStage handshakeStage3 = HandshakeStage.EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY;
                            AGTHandShakeStateMachine.State.DeviceInfoWithFeatures deviceInfoWithFeatures = (AGTHandShakeStateMachine.State.DeviceInfoWithFeatures) state;
                            AGTOperation aGTOperation4 = new AGTOperation(new HawkeyeAgtNonExtendedPayloadPackager(new HawkeyeAgtNonExtendedPayloadPackager.PackagerConfig(deviceInfoWithFeatures.getDeviceInfo().getProtocolVersion().getMaxTransactionalSize(), deviceInfoWithFeatures.getDeviceInfo().getProtocolVersion().getMtu())), this.logger);
                            Accessories.Command command3 = Accessories.Command.GET_FIRMWARE_INFORMATION;
                            c00291.L$0 = this;
                            c00291.label = 3;
                        } else if (state instanceof AGTHandShakeStateMachine.State.DeviceInfoWithFeaturesAndFirmware) {
                            HandshakeStage handshakeStage4 = HandshakeStage.EXPECT_CENTRAL_INFORMATION_QUERY;
                            AGTHandShakeStateMachine.State.DeviceInfoWithFeaturesAndFirmware deviceInfoWithFeaturesAndFirmware = (AGTHandShakeStateMachine.State.DeviceInfoWithFeaturesAndFirmware) state;
                            AGTOperation aGTOperation5 = new AGTOperation(new HawkeyeAgtNonExtendedPayloadPackager(new HawkeyeAgtNonExtendedPayloadPackager.PackagerConfig(deviceInfoWithFeaturesAndFirmware.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMaxTransactionalSize(), deviceInfoWithFeaturesAndFirmware.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMtu())), this.logger);
                            HawkeyeAGTDirective.Discover discover = HawkeyeAGTDirective.Discover.INSTANCE;
                            c00291.L$0 = this;
                            c00291.label = 4;
                        } else {
                            if (state instanceof AGTHandShakeStateMachine.State.LinkInformation) {
                                AGTHandShakeStateMachine.State.LinkInformation linkInformation = (AGTHandShakeStateMachine.State.LinkInformation) state;
                                AGTOperation aGTOperation6 = new AGTOperation(new HawkeyeAgtNonExtendedPayloadPackager(new HawkeyeAgtNonExtendedPayloadPackager.PackagerConfig(linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMaxTransactionalSize(), linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMtu())), this.logger);
                                HandshakeStage handshakeStage5 = HandshakeStage.READY;
                                c00291.L$0 = this;
                                c00291.L$1 = state;
                                c00291.L$2 = aGTOperation6;
                                c00291.label = 5;
                                objSuspendUntilStage = suspendUntilStage(handshakeStage5, c00291);
                                if (objSuspendUntilStage != coroutine_suspended) {
                                    hawkeyeAGTHandshakeHandler = this;
                                    aGTOperation = aGTOperation6;
                                    if (((HandshakeStage) objSuspendUntilStage) == HandshakeStage.READY) {
                                        BluetoothPeripheral bluetoothPeripheral = hawkeyeAGTHandshakeHandler.peripheral;
                                        Central.CentralInformation information = ((AGTHandShakeStateMachine.State.LinkInformation) state).getInformation();
                                        c00291.L$0 = hawkeyeAGTHandshakeHandler;
                                        c00291.L$1 = null;
                                        c00291.L$2 = null;
                                        c00291.label = 6;
                                    }
                                    this = hawkeyeAGTHandshakeHandler;
                                    break;
                                }
                                return coroutine_suspended;
                            }
                            if (state instanceof AGTHandShakeStateMachine.State.Ready) {
                                this.gadgetState.setValue(((AGTHandShakeStateMachine.State.Ready) state).getGadget());
                            }
                            this.initializeHandShakeFallback();
                        }
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
                this = (HawkeyeAGTHandshakeHandler) c00291.L$0;
                ResultKt.throwOnFailure(objSuspendUntilStage);
                this.initializeHandShakeFallback();
                return Unit.INSTANCE;
            case 5:
                aGTOperation = (AGTOperation) c00291.L$2;
                state = (AGTHandShakeStateMachine.State) c00291.L$1;
                hawkeyeAGTHandshakeHandler = (HawkeyeAGTHandshakeHandler) c00291.L$0;
                ResultKt.throwOnFailure(objSuspendUntilStage);
                if (((HandshakeStage) objSuspendUntilStage) == HandshakeStage.READY) {
                    BluetoothPeripheral bluetoothPeripheral2 = hawkeyeAGTHandshakeHandler.peripheral;
                    Central.CentralInformation information2 = ((AGTHandShakeStateMachine.State.LinkInformation) state).getInformation();
                    c00291.L$0 = hawkeyeAGTHandshakeHandler;
                    c00291.L$1 = null;
                    c00291.L$2 = null;
                    c00291.label = 6;
                    break;
                }
                this = hawkeyeAGTHandshakeHandler;
                this.initializeHandShakeFallback();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r7.emit((java.lang.Object) null, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resetHandshakeHandlerStage(HandshakeStage handshakeStage, Continuation<? super Unit> continuation) {
        C00301 c00301;
        if (continuation instanceof C00301) {
            c00301 = (C00301) continuation;
            int i = c00301.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00301.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00301 = new C00301(continuation);
            }
        } else {
            c00301 = new C00301(continuation);
        }
        Object obj = c00301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00301.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this._state.getValue() != handshakeStage) {
                MutableStateFlow<HandshakeStage> mutableStateFlow = this._state;
                c00301.L$0 = this;
                c00301.label = 1;
                if (mutableStateFlow.emit(handshakeStage, c00301) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            this = (HawkeyeAGTHandshakeHandler) c00301.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (HawkeyeAGTHandshakeHandler) c00301.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.timeSinceLastCharacteristicChangeInMillis = null;
        return Unit.INSTANCE;
        MutableStateFlow<Gadget> mutableStateFlow2 = this.gadgetState;
        c00301.L$0 = this;
        c00301.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        if (r7.sendControlCommand(r5, r8, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeControlCommand(HandshakeStage handshakeStage, AGTOperation aGTOperation, Accessories.Command command, Continuation<? super Unit> continuation) {
        C00281 c00281;
        if (continuation instanceof C00281) {
            c00281 = (C00281) continuation;
            int i = c00281.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00281.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00281 = new C00281(continuation);
            }
        } else {
            c00281 = new C00281(continuation);
        }
        Object objSuspendUntilStage = c00281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00281.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSuspendUntilStage);
            c00281.L$0 = this;
            c00281.L$1 = handshakeStage;
            c00281.L$2 = aGTOperation;
            c00281.L$3 = command;
            c00281.label = 1;
            objSuspendUntilStage = suspendUntilStage(handshakeStage, c00281);
            if (objSuspendUntilStage != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            command = (Accessories.Command) c00281.L$3;
            aGTOperation = (AGTOperation) c00281.L$2;
            handshakeStage = (HandshakeStage) c00281.L$1;
            this = (HawkeyeAGTHandshakeHandler) c00281.L$0;
            ResultKt.throwOnFailure(objSuspendUntilStage);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSuspendUntilStage);
        }
        return Unit.INSTANCE;
        if (((HandshakeStage) objSuspendUntilStage) != handshakeStage) {
            return Unit.INSTANCE;
        }
        BluetoothPeripheral bluetoothPeripheral = this.peripheral;
        c00281.L$0 = null;
        c00281.L$1 = null;
        c00281.L$2 = null;
        c00281.L$3 = null;
        c00281.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        if (r7.sendDirective(r5, r8, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeAlexaDirective(HandshakeStage handshakeStage, AGTOperation aGTOperation, HawkeyeAGTDirective hawkeyeAGTDirective, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objSuspendUntilStage = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSuspendUntilStage);
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = handshakeStage;
            anonymousClass1.L$2 = aGTOperation;
            anonymousClass1.L$3 = hawkeyeAGTDirective;
            anonymousClass1.label = 1;
            objSuspendUntilStage = suspendUntilStage(handshakeStage, anonymousClass1);
            if (objSuspendUntilStage != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            hawkeyeAGTDirective = (HawkeyeAGTDirective) anonymousClass1.L$3;
            aGTOperation = (AGTOperation) anonymousClass1.L$2;
            handshakeStage = (HandshakeStage) anonymousClass1.L$1;
            this = (HawkeyeAGTHandshakeHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objSuspendUntilStage);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSuspendUntilStage);
        }
        return Unit.INSTANCE;
        if (((HandshakeStage) objSuspendUntilStage) != handshakeStage) {
            return Unit.INSTANCE;
        }
        BluetoothPeripheral bluetoothPeripheral = this.peripheral;
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$suspendUntilStage$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$suspendUntilStage$2", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HandshakeStage>, Object> {
        final /* synthetic */ HandshakeStage $handshakeStage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HandshakeStage handshakeStage, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$handshakeStage = handshakeStage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyeAGTHandshakeHandler.this.new AnonymousClass2(this.$handshakeStage, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HandshakeStage> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$suspendUntilStage$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeAGTHandshakeHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler$suspendUntilStage$2$1", f = "HawkeyeAGTHandshakeHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<HandshakeStage, Continuation<? super Boolean>, Object> {
            final /* synthetic */ HandshakeStage $handshakeStage;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(HandshakeStage handshakeStage, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$handshakeStage = handshakeStage;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handshakeStage, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(HandshakeStage handshakeStage, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(handshakeStage, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((HandshakeStage) this.L$0) == this.$handshakeStage);
            }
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
            SharedFlow<HandshakeStage> state = HawkeyeAGTHandshakeHandler.this.getState();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handshakeStage, null);
            this.label = 1;
            Object objFirst = FlowKt.first(state, anonymousClass1, this);
            return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
        }
    }

    private final Object suspendUntilStage(HandshakeStage handshakeStage, Continuation<? super HandshakeStage> continuation) {
        return TimeoutKt.withTimeoutOrNull(10000L, new AnonymousClass2(handshakeStage, null), continuation);
    }

    public final void initializeHandShakeFallback() {
        this.timeSinceLastCharacteristicChangeInMillis = Long.valueOf(new Date().getTime());
    }
}
