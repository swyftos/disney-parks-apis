package com.disney.wdpro.hawkeye.headless.agt.ota.firmware;

import com.disney.wdpro.hawkeye.headless.agt.control.HawkeyeAGTControlResponse;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtPayloadPackager;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Common;
import com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0001-BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0019\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010$J!\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010(J!\u0010)\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#2\u0006\u0010'\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010*J!\u0010+\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#2\u0006\u0010'\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010*J\f\u0010,\u001a\u00020!*\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/firmware/HawkeyeFirmwareOTAOperationHandler;", "", "bluetoothPeripheral", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "payloadPackager", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;", "controlBuffer", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "otaBuffer", "controlRxChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "maxTransactionalSize", "", "maxTransmissionUnit", "(Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;Lkotlinx/coroutines/channels/Channel;II)V", "dataTransferProgress", "lastEmittedProgressTimestamp", "", "maxProgress", "normalizedProgress", "previouslyEmittedProgress", "progressState", "getProgressState", "()Lkotlinx/coroutines/channels/Channel;", "didReceiveOTAData", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitNewProgress", "", "execute", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "version", "", "otaFileData", "", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendApplyFirmware", "fileVersion", "buffer", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendOTAData", "([BLcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUpdateComponentSegmentCommand", "bytesToHex", "HawkeyeOTAUpdateFailedException", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class HawkeyeFirmwareOTAOperationHandler {
    private final BluetoothPeripheral bluetoothPeripheral;
    private final HawkeyeAgtResponseBuffer controlBuffer;
    private final Channel<HawkeyeAGTControlResponse> controlRxChannel;
    private int dataTransferProgress;
    private volatile long lastEmittedProgressTimestamp;
    private int maxProgress;
    private final int maxTransactionalSize;
    private final int maxTransmissionUnit;
    private int normalizedProgress;
    private final HawkeyeAgtResponseBuffer otaBuffer;
    private final HawkeyeAgtPayloadPackager payloadPackager;
    private volatile int previouslyEmittedProgress;
    private final Channel<Integer> progressState;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {}, l = {68}, m = "didReceiveOTAData", n = {}, s = {})
    static final class C00321 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00321(Continuation<? super C00321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeFirmwareOTAOperationHandler.this.didReceiveOTAData(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {}, l = {58}, m = "execute", n = {}, s = {})
    static final class C00331 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00331(Continuation<? super C00331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeFirmwareOTAOperationHandler.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$sendApplyFirmware$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {0, 0, 0}, l = {237}, m = "sendApplyFirmware", n = {"this", "this_$iv", "nextId$iv"}, s = {"L$0", "L$1", "B$0"})
    static final class C00341 extends ContinuationImpl {
        byte B$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00341(Continuation<? super C00341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeFirmwareOTAOperationHandler.this.sendApplyFirmware(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$sendOTAData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {0, 0, 0, 0, 0, 0}, l = {171}, m = "sendOTAData", n = {"this", "buffer", "dataSegments", "this_$iv", "index$iv", "nextId$iv"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0", "B$0"})
    static final class C00351 extends ContinuationImpl {
        byte B$0;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00351(Continuation<? super C00351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeFirmwareOTAOperationHandler.this.sendOTAData(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$sendUpdateComponentSegmentCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {0, 0, 0}, l = {130}, m = "sendUpdateComponentSegmentCommand", n = {"this", "this_$iv", "nextId$iv"}, s = {"L$0", "L$1", "B$0"})
    static final class C00361 extends ContinuationImpl {
        byte B$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00361(Continuation<? super C00361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeFirmwareOTAOperationHandler.this.sendUpdateComponentSegmentCommand(null, null, this);
        }
    }

    public HawkeyeFirmwareOTAOperationHandler(BluetoothPeripheral bluetoothPeripheral, HawkeyeAgtPayloadPackager payloadPackager, HawkeyeAgtResponseBuffer controlBuffer, HawkeyeAgtResponseBuffer otaBuffer, Channel<HawkeyeAGTControlResponse> controlRxChannel, int i, int i2) {
        Intrinsics.checkNotNullParameter(bluetoothPeripheral, "bluetoothPeripheral");
        Intrinsics.checkNotNullParameter(payloadPackager, "payloadPackager");
        Intrinsics.checkNotNullParameter(controlBuffer, "controlBuffer");
        Intrinsics.checkNotNullParameter(otaBuffer, "otaBuffer");
        Intrinsics.checkNotNullParameter(controlRxChannel, "controlRxChannel");
        this.bluetoothPeripheral = bluetoothPeripheral;
        this.payloadPackager = payloadPackager;
        this.controlBuffer = controlBuffer;
        this.otaBuffer = otaBuffer;
        this.controlRxChannel = controlRxChannel;
        this.maxTransactionalSize = i;
        this.maxTransmissionUnit = i2;
        Channel<Integer> channelChannel$default = ChannelKt.Channel$default(-1, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        channelChannel$default.trySend-JP2dKIU(0);
        this.progressState = channelChannel$default;
        this.lastEmittedProgressTimestamp = System.currentTimeMillis();
        this.previouslyEmittedProgress = -1;
    }

    public final Channel<Integer> getProgressState() {
        return this.progressState;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object execute(String str, byte[] bArr, Continuation<? super HawkeyeResult<Unit>> continuation) {
        C00331 c00331;
        if (continuation instanceof C00331) {
            c00331 = (C00331) continuation;
            int i = c00331.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00331.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00331 = new C00331(continuation);
            }
        } else {
            c00331 = new C00331(continuation);
        }
        Object obj = c00331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00331.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                this.maxProgress = ((int) (bArr.length / this.maxTransactionalSize)) + ((int) (bArr.length / this.maxTransmissionUnit));
                BluetoothPeripheral bluetoothPeripheral = this.bluetoothPeripheral;
                HawkeyeFirmwareOTAOperationHandler$execute$2$1 hawkeyeFirmwareOTAOperationHandler$execute$2$1 = new HawkeyeFirmwareOTAOperationHandler$execute$2$1(this, bArr, str, null);
                c00331.label = 1;
                if (bluetoothPeripheral.executeHighBandwidthTransaction(hawkeyeFirmwareOTAOperationHandler$execute$2$1, c00331) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return new HawkeyeResult.Success(Unit.INSTANCE);
        } catch (Exception e) {
            return new HawkeyeResult.Failure(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object didReceiveOTAData(Continuation<? super Boolean> continuation) {
        C00321 c00321;
        if (continuation instanceof C00321) {
            c00321 = (C00321) continuation;
            int i = c00321.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00321.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00321 = new C00321(continuation);
            }
        } else {
            c00321 = new C00321(continuation);
        }
        Object objWithTimeoutOrNull = c00321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00321.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1 hawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1 = new HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1(this, null);
            c00321.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(1000L, hawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1, c00321);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        HawkeyeAGTControlResponse.UpdateSegmentCommandResponse updateSegmentCommandResponse = (HawkeyeAGTControlResponse.UpdateSegmentCommandResponse) objWithTimeoutOrNull;
        if (updateSegmentCommandResponse == null || Common.ErrorCode.SUCCESS != updateSegmentCommandResponse.getError()) {
            LogInstrumentation.d("OTA:HANDLER", "Segment response had an error throwing exception");
            z = false;
        } else {
            LogInstrumentation.d("OTA:HANDLER", "Segment was received with success");
        }
        return Boxing.boxBoolean(z);
    }

    private final String bytesToHex(byte[] bArr) {
        return ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler.bytesToHex.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                return invoke(b.byteValue());
            }

            public final CharSequence invoke(byte b) {
                String string = Integer.toString(b & 255, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
                return StringsKt.padStart(string, 2, '0');
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x010b A[Catch: all -> 0x0151, Exception -> 0x0155, TryCatch #5 {Exception -> 0x0155, all -> 0x0151, blocks: (B:52:0x015a, B:37:0x0105, B:39:0x010b, B:41:0x012d, B:55:0x0165, B:56:0x016a, B:32:0x00ba, B:34:0x00f5, B:36:0x00f9, B:61:0x0175, B:62:0x017a), top: B:73:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:41:0x012d A[Catch: all -> 0x0151, Exception -> 0x0155, TRY_LEAVE, TryCatch #5 {Exception -> 0x0155, all -> 0x0151, blocks: (B:52:0x015a, B:37:0x0105, B:39:0x010b, B:41:0x012d, B:55:0x0165, B:56:0x016a, B:32:0x00ba, B:34:0x00f5, B:36:0x00f9, B:61:0x0175, B:62:0x017a), top: B:73:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:43:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0140  */
    /* JADX WARN: Code duplicated, block: B:51:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x0164  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0140 -> B:45:0x0143). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0159 -> B:52:0x015a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sendUpdateComponentSegmentCommand(byte[] r13, com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler.sendUpdateComponentSegmentCommand(byte[], com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f4 A[Catch: all -> 0x01ba, Exception -> 0x01be, TryCatch #4 {Exception -> 0x01be, all -> 0x01ba, blocks: (B:27:0x008e, B:29:0x00f4, B:31:0x00f8, B:56:0x01d1, B:57:0x01e6), top: B:66:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00f8 A[Catch: all -> 0x01ba, Exception -> 0x01be, TRY_LEAVE, TryCatch #4 {Exception -> 0x01be, all -> 0x01ba, blocks: (B:27:0x008e, B:29:0x00f4, B:31:0x00f8, B:56:0x01d1, B:57:0x01e6), top: B:66:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d1 A[Catch: all -> 0x01ba, Exception -> 0x01be, TRY_ENTER, TryCatch #4 {Exception -> 0x01be, all -> 0x01ba, blocks: (B:27:0x008e, B:29:0x00f4, B:31:0x00f8, B:56:0x01d1, B:57:0x01e6), top: B:66:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0104 -> B:33:0x010d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0186 -> B:40:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0195 -> B:41:0x0193). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01c2 -> B:54:0x01c6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sendOTAData(byte[] r25, com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler.sendOTAData(byte[], com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void emitNewProgress() {
        int i = this.dataTransferProgress + 1;
        this.dataTransferProgress = i;
        this.normalizedProgress = MathKt.roundToInt((i / this.maxProgress) * 100);
        LogInstrumentation.d("OTA:PROGRESS", "progress emitted " + this.normalizedProgress);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.lastEmittedProgressTimestamp;
        LogInstrumentation.d("OTA:PROGRESS", "time since last progress update: " + j);
        if (j <= 1000 || this.normalizedProgress == this.previouslyEmittedProgress) {
            return;
        }
        LogInstrumentation.d("OTA:PROGRESS", "delivered:" + ChannelResult.isSuccess-impl(this.progressState.trySend-JP2dKIU(Integer.valueOf(this.normalizedProgress))));
        this.lastEmittedProgressTimestamp = jCurrentTimeMillis;
        this.previouslyEmittedProgress = this.normalizedProgress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00e7 A[Catch: all -> 0x0137, Exception -> 0x013b, TryCatch #8 {Exception -> 0x013b, all -> 0x0137, blocks: (B:31:0x00e1, B:33:0x00e7, B:35:0x0109), top: B:72:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0109 A[Catch: all -> 0x0137, Exception -> 0x013b, TRY_LEAVE, TryCatch #8 {Exception -> 0x013b, all -> 0x0137, blocks: (B:31:0x00e1, B:33:0x00e7, B:35:0x0109), top: B:72:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0122 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0123  */
    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0123 -> B:39:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x013f -> B:74:0x0143). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sendApplyFirmware(java.lang.String r12, com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler.sendApplyFirmware(java.lang.String, com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: HawkeyeFirmwareOTAOperationHandler.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/firmware/HawkeyeFirmwareOTAOperationHandler$HawkeyeOTAUpdateFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HawkeyeOTAUpdateFailedException extends Exception {
        public HawkeyeOTAUpdateFailedException() {
            super("Something went wrong when trying to update the firmware of the device");
        }
    }
}
