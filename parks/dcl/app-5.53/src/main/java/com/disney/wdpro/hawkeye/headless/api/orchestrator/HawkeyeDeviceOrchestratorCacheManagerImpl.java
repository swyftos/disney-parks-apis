package com.disney.wdpro.hawkeye.headless.api.orchestrator;

import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: HawkeyeDeviceOrchestratorCacheManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0001\u0018\u0000 &2\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorCacheManagerImpl;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorCacheManager;", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "agtLogger", "", "bandConnectionKeepAliveTimeout", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;J)V", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestrator;", "orchestrator", "Lkotlinx/coroutines/CoroutineScope;", "apiScope", "", "addOrchestratorToCache", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestrator;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeOrchestratorFromCache", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestrator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/UUID;", "hubId", "getOrchestratorByHubId", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deviceAddress", "getOrchestratorByDeviceAddress", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "J", "", "_hawkeyeOrchestratorCache", "Ljava/util/List;", "", "Lkotlinx/coroutines/Job;", "disconnectionJobs", "Ljava/util/Map;", "", "getHawkeyeOrchestratorCache", "()Ljava/util/List;", "hawkeyeOrchestratorCache", "Companion", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeDeviceOrchestratorCacheManagerImpl implements HawkeyeDeviceOrchestratorCacheManager {
    private List<HawkeyeDeviceOrchestrator> _hawkeyeOrchestratorCache;
    private final HawkeyeAGTLogger agtLogger;
    private final long bandConnectionKeepAliveTimeout;
    private Map<UUID, Job> disconnectionJobs;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl$addOrchestratorToCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeDeviceOrchestratorCacheManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl", f = "HawkeyeDeviceOrchestratorCacheManager.kt", i = {0, 0, 0}, l = {55}, m = "addOrchestratorToCache", n = {"this", "orchestrator", "apiScope"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeDeviceOrchestratorCacheManagerImpl.this.addOrchestratorToCache(null, null, this);
        }
    }

    public HawkeyeDeviceOrchestratorCacheManagerImpl(HawkeyeAGTLogger agtLogger, long j) {
        Intrinsics.checkNotNullParameter(agtLogger, "agtLogger");
        this.agtLogger = agtLogger;
        this.bandConnectionKeepAliveTimeout = j;
        this._hawkeyeOrchestratorCache = new ArrayList();
        this.disconnectionJobs = new LinkedHashMap();
    }

    private final List<HawkeyeDeviceOrchestrator> getHawkeyeOrchestratorCache() {
        return this._hawkeyeOrchestratorCache;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManager
    public Object addOrchestratorToCache(HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator, CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object next;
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
            Iterator<T> it = getHawkeyeOrchestratorCache().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((HawkeyeDeviceOrchestrator) next).getHub().getId(), hawkeyeDeviceOrchestrator.getHub().getId()));
            if (next == null) {
                if (this._hawkeyeOrchestratorCache.size() == 5) {
                    HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator2 = this._hawkeyeOrchestratorCache.get(0);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = hawkeyeDeviceOrchestrator;
                    anonymousClass1.L$2 = coroutineScope;
                    anonymousClass1.label = 1;
                    if (removeOrchestratorFromCache(hawkeyeDeviceOrchestrator2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        coroutineScope = (CoroutineScope) anonymousClass1.L$2;
        hawkeyeDeviceOrchestrator = (HawkeyeDeviceOrchestrator) anonymousClass1.L$1;
        this = (HawkeyeDeviceOrchestratorCacheManagerImpl) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        this._hawkeyeOrchestratorCache.add(hawkeyeDeviceOrchestrator);
        this.agtLogger.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Adding orchestrator: " + hawkeyeDeviceOrchestrator.getHub().getId()));
        FlowKt.launchIn(FlowKt.onEach(hawkeyeDeviceOrchestrator.getSubscriberCount(), this.new AnonymousClass3(hawkeyeDeviceOrchestrator, coroutineScope, null)), coroutineScope);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl$addOrchestratorToCache$3, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeDeviceOrchestratorCacheManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "count", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl$addOrchestratorToCache$3", f = "HawkeyeDeviceOrchestratorCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineScope $apiScope;
        final /* synthetic */ HawkeyeDeviceOrchestrator $orchestrator;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator, CoroutineScope coroutineScope, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$orchestrator = hawkeyeDeviceOrchestrator;
            this.$apiScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = HawkeyeDeviceOrchestratorCacheManagerImpl.this.new AnonymousClass3(this.$orchestrator, this.$apiScope, continuation);
            anonymousClass3.I$0 = ((Number) obj).intValue();
            return anonymousClass3;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.I$0 == 0) {
                HawkeyeDeviceOrchestratorCacheManagerImpl.this.disconnectionJobs.put(this.$orchestrator.getHub().getId(), BuildersKt.launch$default(this.$apiScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(HawkeyeDeviceOrchestratorCacheManagerImpl.this, this.$orchestrator, null), 3, (Object) null));
            } else {
                HawkeyeDeviceOrchestratorCacheManagerImpl.this.agtLogger.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Cancelling Disconnection Job for: " + this.$orchestrator.getHub().getId()));
                Job job = (Job) HawkeyeDeviceOrchestratorCacheManagerImpl.this.disconnectionJobs.get(this.$orchestrator.getHub().getId());
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl$addOrchestratorToCache$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeDeviceOrchestratorCacheManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl$addOrchestratorToCache$3$1", f = "HawkeyeDeviceOrchestratorCacheManager.kt", i = {0}, l = {62, 65}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ HawkeyeDeviceOrchestrator $orchestrator;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HawkeyeDeviceOrchestratorCacheManagerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(HawkeyeDeviceOrchestratorCacheManagerImpl hawkeyeDeviceOrchestratorCacheManagerImpl, HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = hawkeyeDeviceOrchestratorCacheManagerImpl;
                this.$orchestrator = hawkeyeDeviceOrchestrator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$orchestrator, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
            
                if (r7.removeOrchestratorFromCache(r1, r6) == r0) goto L17;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = (CoroutineScope) this.L$0;
                    long j = this.this$0.bandConnectionKeepAliveTimeout;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (DelayKt.delay(j, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    this.this$0.agtLogger.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Removing Orchestrator: " + this.$orchestrator.getHub().getId()));
                    HawkeyeDeviceOrchestratorCacheManagerImpl hawkeyeDeviceOrchestratorCacheManagerImpl = this.this$0;
                    HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator = this.$orchestrator;
                    this.L$0 = null;
                    this.label = 2;
                }
                return Unit.INSTANCE;
            }
        }
    }

    public Object removeOrchestratorFromCache(HawkeyeDeviceOrchestrator hawkeyeDeviceOrchestrator, Continuation<? super Unit> continuation) {
        this.agtLogger.log(new HawkeyeAGTLogEvent.OrchestratorConnectionEvent("Removing orchestrator: " + hawkeyeDeviceOrchestrator.getHub().getId()));
        this._hawkeyeOrchestratorCache.remove(hawkeyeDeviceOrchestrator);
        Object objRecycle = hawkeyeDeviceOrchestrator.recycle(continuation);
        return objRecycle == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRecycle : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManager
    public Object getOrchestratorByHubId(UUID uuid, Continuation<? super HawkeyeDeviceOrchestrator> continuation) {
        for (Object obj : getHawkeyeOrchestratorCache()) {
            if (Intrinsics.areEqual(((HawkeyeDeviceOrchestrator) obj).getHub().getId(), uuid)) {
                return obj;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManager
    public Object getOrchestratorByDeviceAddress(String str, Continuation<? super HawkeyeDeviceOrchestrator> continuation) {
        for (Object obj : getHawkeyeOrchestratorCache()) {
            if (Intrinsics.areEqual(((HawkeyeDeviceOrchestrator) obj).getPeripheral().getAddress(), str)) {
                return obj;
            }
        }
        return null;
    }
}
