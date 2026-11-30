package com.disney.wdpro.hawkeye.headless.api.orchestrator;

import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionManagerConfig;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.j;
import ct.HawkeyePeripheralBatteryStatus;
import ct.HawkeyePeripheralDeviceStatus;
import ct.HawkeyePeripheralPersonalizedColor;
import dt.HawkeyeAGTAssetUpdateConfig;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import mt.HawkeyeDevice;
import mt.HawkeyePersonalizedColor;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.c0;
import zm0.h0;
import zm0.j0;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001aJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000eH\u0096@¢\u0006\u0004\b\u001f\u0010\u0011J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010 \u001a\u00020\u0014H\u0096@¢\u0006\u0004\b!\u0010\"J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010 \u001a\u00020\u0014H\u0096@¢\u0006\u0004\b#\u0010\"J&\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010$\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0096@¢\u0006\u0004\b'\u0010(J.\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0096@¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b/\u0010\u0011J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010 \u001a\u00020\u0014H\u0096@¢\u0006\u0004\b0\u0010\"J\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010 \u001a\u00020\u0014H\u0096@¢\u0006\u0004\b1\u0010\"J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u00102\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b3\u0010\"J\u0010\u00104\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b4\u0010\u0011J\u0010\u00105\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b5\u0010\u0011J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000eH\u0096@¢\u0006\u0004\b6\u0010\u0011J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u00108\u001a\u000207H\u0096@¢\u0006\u0004\b9\u0010:R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@R\u001a\u0010A\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001c0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020O0N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/d;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;", "Lmt/b;", "device", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "peripheral", "Lbt/c;", "agtLogger", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "deviceStateDao", "<init>", "(Lmt/b;Lcom/disney/wdpro/hawkeye/headless/agt/e;Lbt/c;Lkotlinx/coroutines/p0;Lcom/disney/wdpro/hawkeye/headless/device_db/b;)V", "Lwt/a;", "Lct/d;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lct/c;", "animation", StringUtils.EMPTY, "p", "(Lct/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "creatorScope", "Llt/b;", "y", "(Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscriberScope", StringUtils.EMPTY, "g", "Lct/f;", "l", "enabled", "j", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "viewModelScope", "Ldt/c;", "assetUpdateConfig", "d", "(Lkotlinx/coroutines/p0;Ldt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "version", StringUtils.EMPTY, "firmwareFile", "b", "(Lkotlinx/coroutines/p0;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "n", "h", "disable", "q", "o", "k", "a", "Lmt/f;", "color", "i", "(Lmt/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmt/b;", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "c", "()Lcom/disney/wdpro/hawkeye/headless/agt/e;", "Lbt/c;", "Lkotlinx/coroutines/p0;", "hub", "Llt/b;", "x", "()Llt/b;", "Lzm0/c0;", "connectionState", "Lzm0/c0;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/j;", "connectionManagerImpl", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/j;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "updateTokenStateForMbp", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "Lkotlinx/coroutines/flow/StateFlow;", StringUtils.EMPTY, "s", "()Lkotlinx/coroutines/flow/StateFlow;", "subscriberCount", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeDeviceOrchestrator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDeviceOrchestrator.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,375:1\n38#2,2:376\n*S KotlinDebug\n*F\n+ 1 HawkeyeDeviceOrchestrator.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl\n*L\n239#1:376,2\n*E\n"})
public final class d implements com.disney.wdpro.hawkeye.headless.api.orchestrator.a {

    @NotNull
    private final bt.c agtLogger;

    @NotNull
    private final j connectionManagerImpl;

    @NotNull
    private final c0<Unit> connectionState;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private HawkeyeDevice device;

    @NotNull
    private final lt.b hub;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.e peripheral;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.usecases.d updateTokenStateForMbp;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lct/a;", "it", StringUtils.EMPTY, "<anonymous>", "(Lct/a;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$1", f = "HawkeyeDeviceOrchestrator.kt", i = {0}, l = {131}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeDeviceOrchestrator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDeviceOrchestrator.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl$1\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,375:1\n38#2,2:376\n*S KotlinDebug\n*F\n+ 1 HawkeyeDeviceOrchestrator.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl$1\n*L\n132#1:376,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<ct.a, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ct.a aVar, Continuation<? super Unit> continuation) {
            return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = d.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            a aVar;
            ct.a aVar2 = (ct.a) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (aVar2 == ct.a.READY_FOR_OPERATION) {
                    com.disney.wdpro.hawkeye.headless.api.usecases.d dVar = d.this.updateTokenStateForMbp;
                    com.disney.wdpro.hawkeye.headless.agt.e peripheral = d.this.getPeripheral();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                    this.label = 1;
                    aVar = this;
                    obj = com.disney.wdpro.hawkeye.headless.api.usecases.d.c(dVar, peripheral, null, aVar, 2, null);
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
            aVar = this;
            wt.a aVar3 = (wt.a) obj;
            d dVar2 = d.this;
            if (aVar3 instanceof wt.a.Failure) {
                dVar2.agtLogger.a(new bt.b.TokenInformationUpdateEvent(((wt.a.Failure) aVar3).getException().getMessage()));
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl", f = "HawkeyeDeviceOrchestrator.kt", i = {1, 1}, l = {142, 146}, m = "getBatteryStatus", n = {"result", "$i$a$-let-HawkeyeDeviceOrchestratorImpl$getBatteryStatus$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.f(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/c;", "handshakeStage", StringUtils.EMPTY, "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$initializeObservers$2", f = "HawkeyeDeviceOrchestrator.kt", i = {0}, l = {169}, m = "invokeSuspend", n = {"handshakeStage"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = d.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.hawkeye.headless.agt.c cVar = (com.disney.wdpro.hawkeye.headless.agt.c) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = d.this;
                dVar.device = HawkeyeDevice.b(dVar.device, null, null, null, mt.d.b(d.this.device, cVar), null, 23, null);
                lt.b bVarM = d.this.m();
                HawkeyeDevice hawkeyeDevice = d.this.device;
                this.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
                this.label = 1;
                if (bVarM.f(hawkeyeDevice, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.d$d, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl", f = "HawkeyeDeviceOrchestrator.kt", i = {}, l = {255}, m = "recycle", n = {}, s = {}, v = 1)
    static final class C0053d extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C0053d(Continuation<? super C0053d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.r(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl", f = "HawkeyeDeviceOrchestrator.kt", i = {0}, l = {306}, m = "setPersonalizedColor", n = {"color"}, s = {"L$0"}, v = 1)
    static final class e extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.i(null, this);
        }
    }

    public d(@NotNull HawkeyeDevice hawkeyeDevice, @NotNull com.disney.wdpro.hawkeye.headless.agt.e eVar, @NotNull bt.c cVar, @NotNull p0 p0Var, @NotNull com.disney.wdpro.hawkeye.headless.device_db.b bVar) {
        Intrinsics.checkNotNullParameter(hawkeyeDevice, "device");
        Intrinsics.checkNotNullParameter(eVar, "peripheral");
        Intrinsics.checkNotNullParameter(cVar, "agtLogger");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        Intrinsics.checkNotNullParameter(bVar, "deviceStateDao");
        this.device = hawkeyeDevice;
        this.peripheral = eVar;
        this.agtLogger = cVar;
        this.coroutineScope = p0Var;
        c0<Unit> c0VarB = j0.b(0, 0, (ym0.a) null, 6, (Object) null);
        this.connectionState = c0VarB;
        this.connectionManagerImpl = new j(new ConnectionManagerConfig(0L, 1, null), k.b(c0VarB));
        this.updateTokenStateForMbp = new com.disney.wdpro.hawkeye.headless.api.usecases.d(bVar);
        String strM = getPeripheral().M();
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        mt.c cVar2 = new mt.c(uuidRandomUUID, strM);
        h0<ot.a> h0VarE = getPeripheral().E();
        this.hub = new lt.b(getPeripheral().K(), getPeripheral().D(), h0VarE, getPeripheral().I(), getPeripheral().C(), getPeripheral().H(), getPeripheral().L(), cVar2);
        k.P(k.U(getPeripheral().J(), new a(null)), p0Var);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object a(@NotNull Continuation<? super wt.a<Unit>> continuation) {
        return getPeripheral().z(continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object b(@NotNull p0 p0Var, @NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return getPeripheral().d0(p0Var, str, bArr, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public com.disney.wdpro.hawkeye.headless.agt.e getPeripheral() {
        return this.peripheral;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object d(@NotNull p0 p0Var, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return getPeripheral().m0(p0Var, hawkeyeAGTAssetUpdateConfig, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object e(boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return getPeripheral().i0(z, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object f(@NotNull Continuation<? super wt.a<HawkeyePeripheralBatteryStatus>> continuation) throws NoWhenBranchMatchedException {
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
        Object objF = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            com.disney.wdpro.hawkeye.headless.agt.e peripheral = getPeripheral();
            bVar.label = 1;
            objF = peripheral.F(bVar);
            if (objF != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wt.a aVar = (wt.a) bVar.L$0;
            ResultKt.throwOnFailure(objF);
            return aVar;
        }
        ResultKt.throwOnFailure(objF);
        wt.a aVar2 = (wt.a) objF;
        if (!(aVar2 instanceof wt.a.Success)) {
            if (aVar2 instanceof wt.a.Failure) {
                return new wt.a.Failure(((wt.a.Failure) aVar2).getException());
            }
            throw new NoWhenBranchMatchedException();
        }
        HawkeyeDevice hawkeyeDevice = this.device;
        this.device = HawkeyeDevice.b(hawkeyeDevice, null, null, mt.d.a(hawkeyeDevice, (HawkeyePeripheralBatteryStatus) ((wt.a.Success) aVar2).a()), null, null, 27, null);
        lt.b bVarM = m();
        HawkeyeDevice hawkeyeDevice2 = this.device;
        bVar.L$0 = aVar2;
        bVar.I$0 = 0;
        bVar.label = 2;
        return bVarM.f(hawkeyeDevice2, bVar) == coroutine_suspended ? coroutine_suspended : aVar2;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object g(@NotNull p0 p0Var, @NotNull Continuation<? super Unit> continuation) {
        this.connectionManagerImpl.c(p0Var);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object h(boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return getPeripheral().k0(z, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object i(@NotNull HawkeyePersonalizedColor hawkeyePersonalizedColor, @NotNull Continuation<? super wt.a<Boolean>> continuation) throws NoWhenBranchMatchedException {
        e eVar;
        d dVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.label = i - Integer.MIN_VALUE;
                dVar = this;
            } else {
                dVar = this;
                eVar = dVar.new e(continuation);
            }
        } else {
            dVar = this;
            eVar = dVar.new e(continuation);
        }
        Object objJ0 = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ0);
            com.disney.wdpro.hawkeye.headless.agt.e peripheral = dVar.getPeripheral();
            int red_0 = hawkeyePersonalizedColor.getRed_0();
            int red_1 = hawkeyePersonalizedColor.getRed_1();
            int red_2 = hawkeyePersonalizedColor.getRed_2();
            HawkeyePeripheralPersonalizedColor hawkeyePeripheralPersonalizedColor = new HawkeyePeripheralPersonalizedColor(red_0, hawkeyePersonalizedColor.getGreen_0(), hawkeyePersonalizedColor.getBlue_0(), red_1, hawkeyePersonalizedColor.getGreen_1(), hawkeyePersonalizedColor.getBlue_1(), red_2, hawkeyePersonalizedColor.getGreen_2(), hawkeyePersonalizedColor.getBlue_2());
            eVar.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyePersonalizedColor);
            eVar.label = 1;
            objJ0 = peripheral.j0(hawkeyePeripheralPersonalizedColor, eVar);
            if (objJ0 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ0);
        }
        wt.a aVar = (wt.a) objJ0;
        if (aVar instanceof wt.a.Success) {
            return aVar;
        }
        if (aVar instanceof wt.a.Failure) {
            return new wt.a.Failure(((wt.a.Failure) aVar).getException());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object j(boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return getPeripheral().h0(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object k(@NotNull Continuation<? super Boolean> continuation) {
        return getPeripheral().P(continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object l(@NotNull Continuation<? super wt.a<HawkeyePeripheralDeviceStatus>> continuation) {
        return getPeripheral().G(continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object n(boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return getPeripheral().g0(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object o(@NotNull Continuation<? super Unit> continuation) {
        Object objA = getPeripheral().A(continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object p(@NotNull ct.c cVar, @NotNull Continuation<? super wt.a<Boolean>> continuation) {
        return getPeripheral().X(cVar, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object q(boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return getPeripheral().f0(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object r(@NotNull Continuation<? super Unit> continuation) {
        C0053d c0053d;
        if (continuation instanceof C0053d) {
            c0053d = (C0053d) continuation;
            int i = c0053d.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0053d.label = i - Integer.MIN_VALUE;
            } else {
                c0053d = new C0053d(continuation);
            }
        } else {
            c0053d = new C0053d(continuation);
        }
        Object obj = c0053d.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0053d.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.headless.agt.e peripheral = getPeripheral();
            c0053d.label = 1;
            if (peripheral.b0(c0053d) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        q0.f(this.coroutineScope, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @NotNull
    public StateFlow<Integer> s() {
        return this.connectionState.i();
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @NotNull
    /* JADX INFO: renamed from: x, reason: from getter and merged with bridge method [inline-methods] */
    public lt.b m() {
        return this.hub;
    }

    @Nullable
    public Object y(@NotNull p0 p0Var, @NotNull Continuation<? super lt.b> continuation) {
        k.P(k.U(m().a(), new c(null)), p0Var);
        return m();
    }
}
