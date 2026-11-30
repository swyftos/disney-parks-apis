package com.disney.wdpro.hawkeye.headless.api.orchestrator;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionManagerConfig;
import com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.j;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.h0;
import po0.j0;
import po0.k;
import qt.HawkeyeAckStatus;
import qt.HawkeyePeripheralBatteryStatus;
import qt.HawkeyePeripheralDeviceStatus;
import qt.HawkeyePeripheralPersonalizedColor;
import rt.HawkeyeAGTAssetUpdateConfig;
import zt.HawkeyeDevice;
import zt.HawkeyeDeviceTokenConfig;
import zt.HawkeyePersonalizedColor;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001aJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000eH\u0096@¢\u0006\u0004\b\u001f\u0010\u0011J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010 \u001a\u00020\u0014H\u0096@¢\u0006\u0004\b!\u0010\"J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010 \u001a\u00020\u0014H\u0096@¢\u0006\u0004\b#\u0010\"J&\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010$\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0096@¢\u0006\u0004\b'\u0010(J.\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0096@¢\u0006\u0004\b-\u0010.J\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u00100\u001a\u00020/H\u0096@¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b3\u0010\u0011J\u001e\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010 \u001a\u00020\u0014H\u0096@¢\u0006\u0004\b4\u0010\"J\u001e\u00105\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010 \u001a\u00020\u0014H\u0096@¢\u0006\u0004\b5\u0010\"J\u001e\u00107\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u00106\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b7\u0010\"J\u0010\u00108\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b8\u0010\u0011J\u0010\u00109\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b9\u0010\u0011J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000eH\u0096@¢\u0006\u0004\b:\u0010\u0011J\u001e\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010<\u001a\u00020;H\u0096@¢\u0006\u0004\b=\u0010>R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010?R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010DR\u001a\u0010E\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001c0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020S0R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/d;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;", "Lzt/b;", "device", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "peripheral", "Lpt/c;", "agtLogger", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "deviceStateDao", "<init>", "(Lzt/b;Lcom/disney/wdpro/hawkeye/headless/agt/e;Lpt/c;Lkotlinx/coroutines/p0;Lcom/disney/wdpro/hawkeye/headless/device_db/b;)V", "Lju/a;", "Lqt/e;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/d;", "animation", "", "k", "(Lqt/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "creatorScope", "Lyt/b;", "z", "(Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscriberScope", "", "f", "Lqt/g;", "l", "enabled", "h", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "viewModelScope", "Lrt/c;", "assetUpdateConfig", "j", "(Lkotlinx/coroutines/p0;Lrt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "version", "", "firmwareFile", "b", "(Lkotlinx/coroutines/p0;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzt/e;", "tokensConfig", "r", "(Lzt/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "n", "g", "disable", "p", "o", "i", "a", "Lzt/h;", "color", "s", "(Lzt/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzt/b;", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "c", "()Lcom/disney/wdpro/hawkeye/headless/agt/e;", "Lpt/c;", "Lkotlinx/coroutines/p0;", "hub", "Lyt/b;", "y", "()Lyt/b;", "Lpo0/c0;", "connectionState", "Lpo0/c0;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/j;", "connectionManagerImpl", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/j;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/e;", "updateTokenStateForMbp", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/e;", "Lkotlinx/coroutines/flow/StateFlow;", "", "t", "()Lkotlinx/coroutines/flow/StateFlow;", "subscriberCount", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeDeviceOrchestrator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDeviceOrchestrator.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,375:1\n38#2,2:376\n*S KotlinDebug\n*F\n+ 1 HawkeyeDeviceOrchestrator.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl\n*L\n239#1:376,2\n*E\n"})
public final class d implements com.disney.wdpro.hawkeye.headless.api.orchestrator.a {

    @NotNull
    private final pt.c agtLogger;

    @NotNull
    private final j connectionManagerImpl;

    @NotNull
    private final c0<Unit> connectionState;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private HawkeyeDevice device;

    @NotNull
    private final yt.b hub;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.e peripheral;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.usecases.e updateTokenStateForMbp;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqt/a;", "it", "", "<anonymous>", "(Lqt/a;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl$1", f = "HawkeyeDeviceOrchestrator.kt", i = {0}, l = {RecyclerViewConstants.PASS_AND_GUESTS_INFO_ITEM}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeDeviceOrchestrator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDeviceOrchestrator.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl$1\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,375:1\n38#2,2:376\n*S KotlinDebug\n*F\n+ 1 HawkeyeDeviceOrchestrator.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorImpl$1\n*L\n132#1:376,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<qt.a, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(qt.a aVar, Continuation<? super Unit> continuation) {
            return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = d.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            a aVar;
            qt.a aVar2 = (qt.a) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (aVar2 == qt.a.READY_FOR_OPERATION) {
                    com.disney.wdpro.hawkeye.headless.api.usecases.e eVar = d.this.updateTokenStateForMbp;
                    com.disney.wdpro.hawkeye.headless.agt.e peripheral = d.this.getPeripheral();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                    this.label = 1;
                    aVar = this;
                    obj = com.disney.wdpro.hawkeye.headless.api.usecases.e.c(eVar, peripheral, null, aVar, 2, null);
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
            ju.a aVar3 = (ju.a) obj;
            d dVar = d.this;
            if (aVar3 instanceof ju.a.Failure) {
                dVar.agtLogger.a(new pt.b.TokenInformationUpdateEvent(((ju.a.Failure) aVar3).getException().getMessage()));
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
            return d.this.e(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/c;", "handshakeStage", "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;)V"}, k = 3, mv = {2, 2, 0})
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
                dVar.device = HawkeyeDevice.b(dVar.device, null, null, null, zt.d.b(d.this.device, cVar), null, 23, null);
                yt.b bVarM = d.this.m();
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
    static final class C0063d extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C0063d(Continuation<? super C0063d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.q(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl", f = "HawkeyeDeviceOrchestrator.kt", i = {0, 1, 1}, l = {231, 236}, m = "setBleTokens", n = {"tokensConfig", "tokensConfig", "result"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class e extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.r(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorImpl", f = "HawkeyeDeviceOrchestrator.kt", i = {0}, l = {306}, m = "setPersonalizedColor", n = {"color"}, s = {"L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.s(null, this);
        }
    }

    public d(@NotNull HawkeyeDevice hawkeyeDevice, @NotNull com.disney.wdpro.hawkeye.headless.agt.e eVar, @NotNull pt.c cVar, @NotNull p0 p0Var, @NotNull com.disney.wdpro.hawkeye.headless.device_db.b bVar) {
        Intrinsics.checkNotNullParameter(hawkeyeDevice, "device");
        Intrinsics.checkNotNullParameter(eVar, "peripheral");
        Intrinsics.checkNotNullParameter(cVar, "agtLogger");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        Intrinsics.checkNotNullParameter(bVar, "deviceStateDao");
        this.device = hawkeyeDevice;
        this.peripheral = eVar;
        this.agtLogger = cVar;
        this.coroutineScope = p0Var;
        c0<Unit> c0VarB = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        this.connectionState = c0VarB;
        this.connectionManagerImpl = new j(new ConnectionManagerConfig(0L, 1, null), k.b(c0VarB));
        this.updateTokenStateForMbp = new com.disney.wdpro.hawkeye.headless.api.usecases.e(bVar);
        String strM = getPeripheral().M();
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        zt.c cVar2 = new zt.c(uuidRandomUUID, strM);
        h0<bu.a> h0VarE = getPeripheral().E();
        this.hub = new yt.b(getPeripheral().K(), getPeripheral().D(), h0VarE, getPeripheral().I(), getPeripheral().C(), getPeripheral().H(), getPeripheral().L(), cVar2);
        k.P(k.U(getPeripheral().J(), new a(null)), p0Var);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object a(@NotNull Continuation<? super ju.a<Unit>> continuation) {
        return getPeripheral().z(continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object b(@NotNull p0 p0Var, @NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super ju.a<Unit>> continuation) {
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
    public Object d(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return getPeripheral().j0(z, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object e(@NotNull Continuation<? super ju.a<HawkeyePeripheralBatteryStatus>> continuation) throws NoWhenBranchMatchedException {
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
            ju.a aVar = (ju.a) bVar.L$0;
            ResultKt.throwOnFailure(objF);
            return aVar;
        }
        ResultKt.throwOnFailure(objF);
        ju.a aVar2 = (ju.a) objF;
        if (!(aVar2 instanceof ju.a.Success)) {
            if (aVar2 instanceof ju.a.Failure) {
                return new ju.a.Failure(((ju.a.Failure) aVar2).getException());
            }
            throw new NoWhenBranchMatchedException();
        }
        HawkeyeDevice hawkeyeDevice = this.device;
        this.device = HawkeyeDevice.b(hawkeyeDevice, null, null, zt.d.a(hawkeyeDevice, (HawkeyePeripheralBatteryStatus) ((ju.a.Success) aVar2).a()), null, null, 27, null);
        yt.b bVarM = m();
        HawkeyeDevice hawkeyeDevice2 = this.device;
        bVar.L$0 = aVar2;
        bVar.I$0 = 0;
        bVar.label = 2;
        return bVarM.f(hawkeyeDevice2, bVar) == coroutine_suspended ? coroutine_suspended : aVar2;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object f(@NotNull p0 p0Var, @NotNull Continuation<? super Unit> continuation) {
        this.connectionManagerImpl.c(p0Var);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object g(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return getPeripheral().l0(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object h(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return getPeripheral().i0(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object i(@NotNull Continuation<? super Boolean> continuation) {
        return getPeripheral().P(continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object j(@NotNull p0 p0Var, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return getPeripheral().n0(p0Var, hawkeyeAGTAssetUpdateConfig, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object k(@NotNull qt.d dVar, @NotNull Continuation<? super ju.a<Boolean>> continuation) {
        return getPeripheral().X(dVar, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object l(@NotNull Continuation<? super ju.a<HawkeyePeripheralDeviceStatus>> continuation) {
        return getPeripheral().G(continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object n(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return getPeripheral().h0(z, continuation);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object o(@NotNull Continuation<? super Unit> continuation) {
        Object objA = getPeripheral().A(continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object p(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return getPeripheral().g0(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object q(@NotNull Continuation<? super Unit> continuation) {
        C0063d c0063d;
        if (continuation instanceof C0063d) {
            c0063d = (C0063d) continuation;
            int i = c0063d.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0063d.label = i - Integer.MIN_VALUE;
            } else {
                c0063d = new C0063d(continuation);
            }
        } else {
            c0063d = new C0063d(continuation);
        }
        Object obj = c0063d.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0063d.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.headless.agt.e peripheral = getPeripheral();
            c0063d.label = 1;
            if (peripheral.b0(c0063d) == coroutine_suspended) {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (r9 == r1) goto L28;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r(@NotNull HawkeyeDeviceTokenConfig hawkeyeDeviceTokenConfig, @NotNull Continuation<? super ju.a<Unit>> continuation) throws NoWhenBranchMatchedException {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.label = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objF0 = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF0);
            com.disney.wdpro.hawkeye.headless.agt.e peripheral = getPeripheral();
            List<String> listB = hawkeyeDeviceTokenConfig.b();
            eVar.L$0 = hawkeyeDeviceTokenConfig;
            eVar.label = 1;
            objF0 = peripheral.f0(listB, eVar);
            if (objF0 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            hawkeyeDeviceTokenConfig = (HawkeyeDeviceTokenConfig) eVar.L$0;
            ResultKt.throwOnFailure(objF0);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF0);
        }
        ju.a aVar = (ju.a) objF0;
        if (aVar instanceof ju.a.Failure) {
            this.agtLogger.a(new pt.b.TokenInformationUpdateEvent(((ju.a.Failure) aVar).getException().getMessage()));
        }
        return new ju.a.Success(Unit.INSTANCE);
        ju.a aVar2 = (ju.a) objF0;
        if (aVar2 instanceof ju.a.Failure) {
            return aVar2;
        }
        if (!(aVar2 instanceof ju.a.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        if (!((HawkeyeAckStatus) ((ju.a.Success) aVar2).a()).getSuccess()) {
            return new ju.a.Failure(new ot.a(null, 1, null));
        }
        com.disney.wdpro.hawkeye.headless.api.usecases.e eVar2 = this.updateTokenStateForMbp;
        com.disney.wdpro.hawkeye.headless.agt.e peripheral2 = getPeripheral();
        Long lBoxLong = Boxing.boxLong(hawkeyeDeviceTokenConfig.getExpirationTimestampMillis());
        eVar.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyeDeviceTokenConfig);
        eVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar2);
        eVar.label = 2;
        objF0 = eVar2.b(peripheral2, lBoxLong, eVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @Nullable
    public Object s(@NotNull HawkeyePersonalizedColor hawkeyePersonalizedColor, @NotNull Continuation<? super ju.a<Boolean>> continuation) throws NoWhenBranchMatchedException {
        f fVar;
        d dVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.label = i - Integer.MIN_VALUE;
                dVar = this;
            } else {
                dVar = this;
                fVar = dVar.new f(continuation);
            }
        } else {
            dVar = this;
            fVar = dVar.new f(continuation);
        }
        Object objK0 = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objK0);
            com.disney.wdpro.hawkeye.headless.agt.e peripheral = dVar.getPeripheral();
            int red_0 = hawkeyePersonalizedColor.getRed_0();
            int red_1 = hawkeyePersonalizedColor.getRed_1();
            int red_2 = hawkeyePersonalizedColor.getRed_2();
            HawkeyePeripheralPersonalizedColor hawkeyePeripheralPersonalizedColor = new HawkeyePeripheralPersonalizedColor(red_0, hawkeyePersonalizedColor.getGreen_0(), hawkeyePersonalizedColor.getBlue_0(), red_1, hawkeyePersonalizedColor.getGreen_1(), hawkeyePersonalizedColor.getBlue_1(), red_2, hawkeyePersonalizedColor.getGreen_2(), hawkeyePersonalizedColor.getBlue_2());
            fVar.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyePersonalizedColor);
            fVar.label = 1;
            objK0 = peripheral.k0(hawkeyePeripheralPersonalizedColor, fVar);
            if (objK0 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objK0);
        }
        ju.a aVar = (ju.a) objK0;
        if (aVar instanceof ju.a.Success) {
            return aVar;
        }
        if (aVar instanceof ju.a.Failure) {
            return new ju.a.Failure(((ju.a.Failure) aVar).getException());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @NotNull
    public StateFlow<Integer> t() {
        return this.connectionState.i();
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.a
    @NotNull
    /* JADX INFO: renamed from: y, reason: from getter and merged with bridge method [inline-methods] */
    public yt.b m() {
        return this.hub;
    }

    @Nullable
    public Object z(@NotNull p0 p0Var, @NotNull Continuation<? super yt.b> continuation) {
        k.P(k.U(m().a(), new c(null)), p0Var);
        return m();
    }
}
