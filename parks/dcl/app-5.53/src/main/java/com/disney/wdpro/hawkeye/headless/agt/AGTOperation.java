package com.disney.wdpro.hawkeye.headless.agt;

import android.bluetooth.BluetoothGattCharacteristic;
import com.disney.wdpro.hawkeye.headless.agt.common.AGTConstants;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtPayloadPackager;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtStreamType;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Common;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ControlEnvelopeKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ResponseKt;
import com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AGTOperation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J!\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J!\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTOperation;", "", "packager", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;", "agtLogger", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "(Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;)V", "sendCentralInformationCommand", "", "bluetoothPeripheral", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "centralInfo", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "(Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendControlCommand", "commandValue", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Command;", "(Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendDirective", "directiveName", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "(Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AGTOperation {
    private final HawkeyeAGTLogger agtLogger;
    private final HawkeyeAgtPayloadPackager packager;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.AGTOperation$sendCentralInformationCommand$1, reason: invalid class name */
    /* JADX INFO: compiled from: AGTOperation.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.AGTOperation", f = "AGTOperation.kt", i = {0}, l = {49}, m = "sendCentralInformationCommand", n = {"bluetoothPeripheral"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AGTOperation.this.sendCentralInformationCommand(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.AGTOperation$sendControlCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AGTOperation.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.AGTOperation", f = "AGTOperation.kt", i = {0}, l = {68}, m = "sendControlCommand", n = {"bluetoothPeripheral"}, s = {"L$0"})
    static final class C00061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00061(Continuation<? super C00061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AGTOperation.this.sendControlCommand(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.AGTOperation$sendDirective$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AGTOperation.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.AGTOperation", f = "AGTOperation.kt", i = {0}, l = {123}, m = "sendDirective", n = {"bluetoothPeripheral"}, s = {"L$0"})
    static final class C00071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00071(Continuation<? super C00071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AGTOperation.this.sendDirective(null, null, this);
        }
    }

    public AGTOperation(HawkeyeAgtPayloadPackager packager, HawkeyeAGTLogger agtLogger) {
        Intrinsics.checkNotNullParameter(packager, "packager");
        Intrinsics.checkNotNullParameter(agtLogger, "agtLogger");
        this.packager = packager;
        this.agtLogger = agtLogger;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sendCentralInformationCommand(BluetoothPeripheral bluetoothPeripheral, Central.CentralInformation centralInformation, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Iterator it;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ControlEnvelopeKt.Dsl.Companion companion = ControlEnvelopeKt.Dsl.INSTANCE;
            Accessories.ControlEnvelope.Builder builderNewBuilder = Accessories.ControlEnvelope.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            ControlEnvelopeKt.Dsl dsl_create = companion._create(builderNewBuilder);
            dsl_create.setCommand(Accessories.Command.GET_CENTRAL_INFORMATION);
            ResponseKt.Dsl.Companion companion2 = ResponseKt.Dsl.INSTANCE;
            Accessories.Response.Builder builderNewBuilder2 = Accessories.Response.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
            ResponseKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            dsl_create2.setErrorCode(Common.ErrorCode.SUCCESS);
            dsl_create2.setCentralInformation(centralInformation);
            dsl_create.setResponse(dsl_create2._build());
            byte[] payload = dsl_create._build().toByteArray();
            HawkeyeAgtPayloadPackager hawkeyeAgtPayloadPackager = this.packager;
            HawkeyeAgtStreamType hawkeyeAgtStreamType = HawkeyeAgtStreamType.CONTROL;
            Intrinsics.checkNotNullExpressionValue(payload, "payload");
            HawkeyeResult<List<byte[]>> hawkeyeResultCreateAgtPackets = hawkeyeAgtPayloadPackager.createAgtPackets(hawkeyeAgtStreamType, 0, 0, payload, false);
            if (hawkeyeResultCreateAgtPackets instanceof HawkeyeResult.Failure) {
                HawkeyeAGTLogger hawkeyeAGTLogger = this.agtLogger;
                String message = ((HawkeyeResult.Failure) hawkeyeResultCreateAgtPackets).getException().getMessage();
                if (message == null) {
                    message = "";
                }
                hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.UnknownFailureEvent("Send Central Information", message));
            } else if (hawkeyeResultCreateAgtPackets instanceof HawkeyeResult.Success) {
                it = ((Iterable) ((HawkeyeResult.Success) hawkeyeResultCreateAgtPackets).getData()).iterator();
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        it = (Iterator) anonymousClass1.L$1;
        bluetoothPeripheral = (BluetoothPeripheral) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            AGTConstants aGTConstants = AGTConstants.INSTANCE;
            UUID serviceUUID$hawkeye_headless_agt_release = aGTConstants.getServiceUUID$hawkeye_headless_agt_release();
            Intrinsics.checkNotNullExpressionValue(serviceUUID$hawkeye_headless_agt_release, "AGTConstants.serviceUUID");
            UUID characteristicTXUUID$hawkeye_headless_agt_release = aGTConstants.getCharacteristicTXUUID$hawkeye_headless_agt_release();
            Intrinsics.checkNotNullExpressionValue(characteristicTXUUID$hawkeye_headless_agt_release, "AGTConstants.characteristicTXUUID");
            BluetoothGattCharacteristic characteristic = bluetoothPeripheral.getCharacteristic(serviceUUID$hawkeye_headless_agt_release, characteristicTXUUID$hawkeye_headless_agt_release);
            if (characteristic != null) {
                anonymousClass1.L$0 = bluetoothPeripheral;
                anonymousClass1.L$1 = it;
                anonymousClass1.label = 1;
                if (bluetoothPeripheral.write(characteristic, bArr, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sendControlCommand(BluetoothPeripheral bluetoothPeripheral, Accessories.Command command, Continuation<? super Unit> continuation) {
        C00061 c00061;
        Iterator it;
        if (continuation instanceof C00061) {
            c00061 = (C00061) continuation;
            int i = c00061.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00061.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00061 = new C00061(continuation);
            }
        } else {
            c00061 = new C00061(continuation);
        }
        Object obj = c00061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00061.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ControlEnvelopeKt.Dsl.Companion companion = ControlEnvelopeKt.Dsl.INSTANCE;
            Accessories.ControlEnvelope.Builder builderNewBuilder = Accessories.ControlEnvelope.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            ControlEnvelopeKt.Dsl dsl_create = companion._create(builderNewBuilder);
            dsl_create.setCommand(command);
            byte[] payload = dsl_create._build().toByteArray();
            HawkeyeAgtPayloadPackager hawkeyeAgtPayloadPackager = this.packager;
            HawkeyeAgtStreamType hawkeyeAgtStreamType = HawkeyeAgtStreamType.CONTROL;
            Intrinsics.checkNotNullExpressionValue(payload, "payload");
            HawkeyeResult<List<byte[]>> hawkeyeResultCreateAgtPackets = hawkeyeAgtPayloadPackager.createAgtPackets(hawkeyeAgtStreamType, 0, 0, payload, false);
            if (hawkeyeResultCreateAgtPackets instanceof HawkeyeResult.Failure) {
                HawkeyeAGTLogger hawkeyeAGTLogger = this.agtLogger;
                String strName = command.name();
                String message = ((HawkeyeResult.Failure) hawkeyeResultCreateAgtPackets).getException().getMessage();
                if (message == null) {
                    message = "";
                }
                hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.UnknownFailureEvent(strName, message));
            } else if (hawkeyeResultCreateAgtPackets instanceof HawkeyeResult.Success) {
                it = ((Iterable) ((HawkeyeResult.Success) hawkeyeResultCreateAgtPackets).getData()).iterator();
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        it = (Iterator) c00061.L$1;
        bluetoothPeripheral = (BluetoothPeripheral) c00061.L$0;
        ResultKt.throwOnFailure(obj);
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            AGTConstants aGTConstants = AGTConstants.INSTANCE;
            UUID serviceUUID$hawkeye_headless_agt_release = aGTConstants.getServiceUUID$hawkeye_headless_agt_release();
            Intrinsics.checkNotNullExpressionValue(serviceUUID$hawkeye_headless_agt_release, "AGTConstants.serviceUUID");
            UUID characteristicTXUUID$hawkeye_headless_agt_release = aGTConstants.getCharacteristicTXUUID$hawkeye_headless_agt_release();
            Intrinsics.checkNotNullExpressionValue(characteristicTXUUID$hawkeye_headless_agt_release, "AGTConstants.characteristicTXUUID");
            BluetoothGattCharacteristic characteristic = bluetoothPeripheral.getCharacteristic(serviceUUID$hawkeye_headless_agt_release, characteristicTXUUID$hawkeye_headless_agt_release);
            if (characteristic != null) {
                c00061.L$0 = bluetoothPeripheral;
                c00061.L$1 = it;
                c00061.label = 1;
                if (bluetoothPeripheral.write(characteristic, bArr, c00061) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0142  */
    /* JADX WARN: Code duplicated, block: B:31:0x016e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x016f  */
    /* JADX WARN: Code duplicated, block: B:38:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x016f -> B:33:0x0174). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sendDirective(com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral r18, com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.AGTOperation.sendDirective(com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral, com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
