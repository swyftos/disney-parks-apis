package com.disney.wdpro.hawkeye.headless.agt.ota.firmware;

import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Common;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.j;
import ym0.k;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u00016BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010!\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b!\u0010\"J&\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0$2\u0006\u0010#\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010+R\u0016\u00103\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010+R\u0016\u00104\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010+R\u0016\u00105\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010+¨\u00067"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/firmware/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "bluetoothPeripheral", "Ljt/e;", "payloadPackager", "Ljt/g;", "controlBuffer", "otaBuffer", "Lym0/g;", "Lvs/b;", "controlRxChannel", StringUtils.EMPTY, "maxTransactionalSize", "maxTransmissionUnit", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/h;Ljt/e;Ljt/g;Ljt/g;Lym0/g;II)V", StringUtils.EMPTY, "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, StringUtils.EMPTY, "j", "([B)Ljava/lang/String;", "otaFileData", "buffer", StringUtils.EMPTY, "s", "([BLjt/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "m", "()V", "fileVersion", "p", "(Ljava/lang/String;Ljt/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "version", "Lwt/a;", "n", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "Ljt/e;", "Ljt/g;", "Lym0/g;", "I", "progressState", "o", "()Lym0/g;", StringUtils.EMPTY, "lastEmittedProgressTimestamp", "J", "previouslyEmittedProgress", "dataTransferProgress", "maxProgress", "normalizedProgress", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeFirmwareOTAOperationHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeFirmwareOTAOperationHandler.kt\ncom/disney/wdpro/hawkeye/headless/agt/ota/firmware/HawkeyeFirmwareOTAOperationHandler\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n+ 3 UpdateComponentSegmentKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/UpdateComponentSegmentKtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ControlEnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ControlEnvelopeKtKt\n+ 6 HawkeyeAgtResponseBuffer.kt\ncom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 ApplyFirmwareKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ApplyFirmwareKtKt\n+ 9 FirmwareInformationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/FirmwareInformationKtKt\n*L\n1#1,250:1\n81#2,4:251\n8#3:255\n1#4:256\n1#4:258\n1#4:285\n1#4:287\n1#4:289\n8#5:257\n8#5:288\n78#6,9:259\n78#6,3:270\n84#6,2:275\n81#6,6:277\n78#6,3:290\n84#6,2:295\n81#6,6:297\n1878#7,2:268\n1869#7,2:273\n1880#7:283\n1869#7,2:293\n8#8:284\n8#9:286\n*S KotlinDebug\n*F\n+ 1 HawkeyeFirmwareOTAOperationHandler.kt\ncom/disney/wdpro/hawkeye/headless/agt/ota/firmware/HawkeyeFirmwareOTAOperationHandler\n*L\n53#1:251,4\n96#1:255\n96#1:256\n102#1:258\n204#1:285\n206#1:287\n214#1:289\n102#1:257\n214#1:288\n109#1:259,9\n146#1:270,3\n146#1:275,2\n146#1:277,6\n219#1:290,3\n219#1:295,2\n219#1:297,6\n145#1:268,2\n165#1:273,2\n145#1:283\n231#1:293,2\n204#1:284\n206#1:286\n*E\n"})
public final class c {

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.ble.h bluetoothPeripheral;

    @NotNull
    private final jt.g controlBuffer;

    @NotNull
    private final ym0.g<vs.b> controlRxChannel;
    private int dataTransferProgress;
    private volatile long lastEmittedProgressTimestamp;
    private int maxProgress;
    private final int maxTransactionalSize;
    private final int maxTransmissionUnit;
    private int normalizedProgress;

    @NotNull
    private final jt.g otaBuffer;

    @NotNull
    private final jt.e payloadPackager;
    private volatile int previouslyEmittedProgress;

    @NotNull
    private final ym0.g<Integer> progressState;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/firmware/c$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Exception {
        public a() {
            super("Something went wrong when trying to update the firmware of the device");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {}, l = {68}, m = "didReceiveOTAData", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.l(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lvs/b$g;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lvs/b$g;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$didReceiveOTAData$updateSegmentResponse$1", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @Instrumented
    static final class C0049c extends SuspendLambda implements Function2<p0, Continuation<? super vs.b.UpdateSegmentCommandResponse>, Object> {
        int label;

        C0049c(Continuation<? super C0049c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new C0049c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LogInstrumentation.d("OTA:HANDLER", "Waiting for the segment update");
                ym0.g gVar = c.this.controlRxChannel;
                this.label = 1;
                obj = gVar.l(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj instanceof vs.b.UpdateSegmentCommandResponse) {
                return (vs.b.UpdateSegmentCommandResponse) obj;
            }
            return null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super vs.b.UpdateSegmentCommandResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {58}, m = "execute", n = {"version", "otaFileData", "$this$runCatching$iv", "$i$f$runCatching", "$i$a$-runCatching-HawkeyeFirmwareOTAOperationHandler$execute$2", "numberOfTransactions", "numberOfPackets"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "F$0", "F$1"}, v = 1)
    static final class d extends ContinuationImpl {
        float F$0;
        float F$1;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.n(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", StringUtils.EMPTY}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler$execute$2$1", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {}, l = {59, 60, 61, 62}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $otaFileData;
        final /* synthetic */ String $version;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(byte[] bArr, String str, Continuation<? super e> continuation) {
            super(1, continuation);
            this.$otaFileData = bArr;
            this.$version = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new e(this.$otaFileData, this.$version, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x005c A[PHI: r8
  0x005c: PHI (r8v7 java.lang.Object) = (r8v6 java.lang.Object), (r8v0 java.lang.Object) binds: [B:21:0x0059, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x0064  */
        /* JADX WARN: Code duplicated, block: B:30:0x0078  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
        
            if (r8.p(r1, r3, r7) == r0) goto L27;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws a {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = c.this;
                byte[] bArr = this.$otaFileData;
                jt.g gVar = cVar.controlBuffer;
                this.label = 1;
                if (cVar.s(bArr, gVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    c cVar2 = c.this;
                    this.label = 3;
                    obj = cVar2.l(this);
                    if (obj != coroutine_suspended) {
                        if (!((Boolean) obj).booleanValue()) {
                            throw new a();
                        }
                        c cVar3 = c.this;
                        String str = this.$version;
                        jt.g gVar2 = cVar3.controlBuffer;
                        this.label = 4;
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        throw new a();
                    }
                    c cVar4 = c.this;
                    String str2 = this.$version;
                    jt.g gVar3 = cVar4.controlBuffer;
                    this.label = 4;
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            return Unit.INSTANCE;
            c cVar5 = c.this;
            byte[] bArr2 = this.$otaFileData;
            jt.g gVar4 = cVar5.otaBuffer;
            this.label = 2;
            if (cVar5.q(bArr2, gVar4, this) != coroutine_suspended) {
                c cVar6 = c.this;
                this.label = 3;
                obj = cVar6.l(this);
                if (obj != coroutine_suspended) {
                    if (!((Boolean) obj).booleanValue()) {
                        throw new a();
                    }
                    c cVar7 = c.this;
                    String str3 = this.$version;
                    jt.g gVar5 = cVar7.controlBuffer;
                    this.label = 4;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {237}, m = "sendApplyFirmware", n = {"fileVersion", "buffer", "applyFirmwareCommand", "controlEnvelope", "this_$iv", "$this$forEach$iv", "packetsResult", "element$iv", "bytes", "gattCharacteristic", "$i$f$executeSingleTransaction", "nextId$iv", "transactionId", "appId", "$i$a$-executeSingleTransaction-HawkeyeFirmwareOTAOperationHandler$sendApplyFirmware$2", "$i$f$forEach", "$i$a$-forEach-HawkeyeFirmwareOTAOperationHandler$sendApplyFirmware$2$1", "$i$a$-let-HawkeyeFirmwareOTAOperationHandler$sendApplyFirmware$2$1$couldWrite$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "I$0", "B$0", "B$1", "I$1", "I$2", "I$3", "I$4", "I$5"}, v = 1)
    static final class f extends ContinuationImpl {
        byte B$0;
        byte B$1;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.p(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {171}, m = "sendOTAData", n = {"otaFileData", "buffer", "dataSegments", "$this$forEachIndexed$iv", "item$iv", "transactionBytes", "this_$iv", "transactionPacketsResult", "$this$forEach$iv", "element$iv", "bytes", "gattCharacteristic", "$i$f$forEachIndexed", "index$iv", "index", "$i$a$-forEachIndexed-HawkeyeFirmwareOTAOperationHandler$sendOTAData$2", "$i$f$executeSingleTransaction", "nextId$iv", "transactionId", "appId", "$i$a$-executeSingleTransaction-HawkeyeFirmwareOTAOperationHandler$sendOTAData$2$1", "$i$f$forEach", "$i$a$-forEach-HawkeyeFirmwareOTAOperationHandler$sendOTAData$2$1$1", "$i$a$-let-HawkeyeFirmwareOTAOperationHandler$sendOTAData$2$1$1$couldWrite$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4", "B$0", "B$1", "I$5", "I$6", "I$7", "I$8", "I$9"}, v = 1)
    static final class g extends ContinuationImpl {
        byte B$0;
        byte B$1;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.q(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler", f = "HawkeyeFirmwareOTAOperationHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {130}, m = "sendUpdateComponentSegmentCommand", n = {"otaFileData", "buffer", "messageDigest", "messageHash", "componentSegment", "envelope", "this_$iv", "packetResult", "packet", "it", "$i$f$executeSingleTransaction", "nextId$iv", "nextTransactionId", "appId", "$i$a$-executeSingleTransaction-HawkeyeFirmwareOTAOperationHandler$sendUpdateComponentSegmentCommand$2", "$i$a$-let-HawkeyeFirmwareOTAOperationHandler$sendUpdateComponentSegmentCommand$2$couldWrite$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "I$0", "B$0", "B$1", "I$1", "I$2", "I$3"}, v = 1)
    static final class h extends ContinuationImpl {
        byte B$0;
        byte B$1;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.s(null, null, this);
        }
    }

    public c(@NotNull com.disney.wdpro.hawkeye.headless.ble.h hVar, @NotNull jt.e eVar, @NotNull jt.g gVar, @NotNull jt.g gVar2, @NotNull ym0.g<vs.b> gVar3, int i, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "bluetoothPeripheral");
        Intrinsics.checkNotNullParameter(eVar, "payloadPackager");
        Intrinsics.checkNotNullParameter(gVar, "controlBuffer");
        Intrinsics.checkNotNullParameter(gVar2, "otaBuffer");
        Intrinsics.checkNotNullParameter(gVar3, "controlRxChannel");
        this.bluetoothPeripheral = hVar;
        this.payloadPackager = eVar;
        this.controlBuffer = gVar;
        this.otaBuffer = gVar2;
        this.controlRxChannel = gVar3;
        this.maxTransactionalSize = i;
        this.maxTransmissionUnit = i2;
        ym0.g<Integer> gVarB = j.b(-1, (ym0.a) null, (Function1) null, 6, (Object) null);
        gVarB.e(0);
        this.progressState = gVarB;
        this.lastEmittedProgressTimestamp = System.currentTimeMillis();
        this.previouslyEmittedProgress = -1;
    }

    private final String j(byte[] bArr) {
        return ArraysKt.joinToString$default(bArr, StringUtils.EMPTY, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.b
            public final Object invoke(Object obj) {
                return c.k(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence k(byte b2) {
        String string = Integer.toString(b2 & 255, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.padStart(string, 2, '0');
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(Continuation<? super Boolean> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objE = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            C0049c c0049c = new C0049c(null);
            bVar.label = 1;
            objE = m3.e(1000L, c0049c, bVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        vs.b.UpdateSegmentCommandResponse updateSegmentCommandResponse = (vs.b.UpdateSegmentCommandResponse) objE;
        if (updateSegmentCommandResponse == null || Common.ErrorCode.SUCCESS != updateSegmentCommandResponse.getError()) {
            LogInstrumentation.d("OTA:HANDLER", "Segment response had an error throwing exception");
            z = false;
        } else {
            LogInstrumentation.d("OTA:HANDLER", "Segment was received with success");
        }
        return Boxing.boxBoolean(z);
    }

    private final void m() {
        int i = this.dataTransferProgress + 1;
        this.dataTransferProgress = i;
        int iRoundToInt = MathKt.roundToInt((i / this.maxProgress) * 100);
        this.normalizedProgress = iRoundToInt;
        LogInstrumentation.d("OTA:PROGRESS", "progress emitted " + iRoundToInt);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.lastEmittedProgressTimestamp;
        LogInstrumentation.d("OTA:PROGRESS", "time since last progress update: " + j);
        if (j <= 1000 || this.normalizedProgress == this.previouslyEmittedProgress) {
            return;
        }
        LogInstrumentation.d("OTA:PROGRESS", "delivered:" + k.j(this.progressState.e(Integer.valueOf(this.normalizedProgress))));
        this.lastEmittedProgressTimestamp = jCurrentTimeMillis;
        this.previouslyEmittedProgress = this.normalizedProgress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x013f A[Catch: all -> 0x01fb, Exception -> 0x01fe, TryCatch #9 {Exception -> 0x01fe, all -> 0x01fb, blocks: (B:32:0x0139, B:34:0x013f, B:36:0x016d, B:55:0x0224), top: B:72:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x016d A[Catch: all -> 0x01fb, Exception -> 0x01fe, TRY_LEAVE, TryCatch #9 {Exception -> 0x01fe, all -> 0x01fb, blocks: (B:32:0x0139, B:34:0x013f, B:36:0x016d, B:55:0x0224), top: B:72:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x01ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x0201  */
    /* JADX WARN: Code duplicated, block: B:52:0x0217  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x01cb -> B:14:0x0073). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0201 -> B:50:0x020d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object p(java.lang.String r24, jt.g r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c.p(java.lang.String, jt.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x019f A[Catch: all -> 0x02c0, Exception -> 0x02c4, TRY_LEAVE, TryCatch #12 {Exception -> 0x02c4, all -> 0x02c0, blocks: (B:36:0x0199, B:38:0x019f, B:44:0x0259, B:71:0x0327), top: B:95:0x0199 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0209 A[Catch: all -> 0x02c8, Exception -> 0x02cc, TRY_LEAVE, TryCatch #10 {Exception -> 0x02cc, all -> 0x02c8, blocks: (B:40:0x01cc, B:42:0x0209), top: B:99:0x01cc }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0285 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0286  */
    /* JADX WARN: Code duplicated, block: B:63:0x02f6 A[Catch: all -> 0x0310, Exception -> 0x0314, TryCatch #9 {Exception -> 0x0314, all -> 0x0310, blocks: (B:61:0x02ec, B:63:0x02f6, B:68:0x0318, B:69:0x0322), top: B:101:0x02ec }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0177 -> B:95:0x0199). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0286 -> B:14:0x009d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x02d0 -> B:51:0x02bb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object q(byte[] r36, jt.g r37, kotlin.coroutines.Continuation<? super kotlin.Unit> r38) {
        /*
            Method dump skipped, instruction units count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c.q(byte[], jt.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence r(byte b2) {
        return String.valueOf((int) b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x016b A[Catch: all -> 0x0209, Exception -> 0x020c, TryCatch #8 {Exception -> 0x020c, all -> 0x0209, blocks: (B:38:0x0165, B:40:0x016b, B:42:0x0199, B:62:0x023f), top: B:86:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0199 A[Catch: all -> 0x0209, Exception -> 0x020c, TRY_LEAVE, TryCatch #8 {Exception -> 0x020c, all -> 0x0209, blocks: (B:38:0x0165, B:40:0x016b, B:42:0x0199, B:62:0x023f), top: B:86:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x01eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x020f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0228  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01ec -> B:14:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x020f -> B:88:0x021e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object s(byte[] r25, jt.g r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instruction units count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c.s(byte[], jt.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object n(@NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                float length = bArr.length / this.maxTransactionalSize;
                float length2 = bArr.length / this.maxTransmissionUnit;
                this.maxProgress = ((int) length) + ((int) length2);
                com.disney.wdpro.hawkeye.headless.ble.h hVar = this.bluetoothPeripheral;
                e eVar = new e(bArr, str, null);
                dVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
                dVar.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                dVar.L$2 = SpillingKt.nullOutSpilledVariable(this);
                dVar.I$0 = 0;
                dVar.I$1 = 0;
                dVar.F$0 = length;
                dVar.F$1 = length2;
                dVar.label = 1;
                if (hVar.l(eVar, dVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return new wt.a.Success(Unit.INSTANCE);
        } catch (Exception e2) {
            return new wt.a.Failure(e2);
        }
    }

    @NotNull
    public final ym0.g<Integer> o() {
        return this.progressState;
    }
}
