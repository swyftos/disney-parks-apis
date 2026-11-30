package com.disney.wdpro.hawkeye.headless.api.orchestrator;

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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0001\u0018\u0000 &2\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/c;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/b;", "Lbt/c;", "agtLogger", StringUtils.EMPTY, "bandConnectionKeepAliveTimeout", "<init>", "(Lbt/c;J)V", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;", "orchestrator", "Lkotlinx/coroutines/p0;", "apiScope", StringUtils.EMPTY, "d", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/UUID;", "hubId", "a", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "deviceAddress", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbt/c;", "J", StringUtils.EMPTY, "_hawkeyeOrchestratorCache", "Ljava/util/List;", StringUtils.EMPTY, "Lkotlinx/coroutines/f2;", "disconnectionJobs", "Ljava/util/Map;", StringUtils.EMPTY, "h", "()Ljava/util/List;", "hawkeyeOrchestratorCache", "Companion", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeDeviceOrchestratorCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDeviceOrchestratorCacheManager.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorCacheManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n295#2,2:117\n295#2,2:119\n295#2,2:121\n*S KotlinDebug\n*F\n+ 1 HawkeyeDeviceOrchestratorCacheManager.kt\ncom/disney/wdpro/hawkeye/headless/api/orchestrator/HawkeyeDeviceOrchestratorCacheManagerImpl\n*L\n53#1:117,2\n100#1:119,2\n109#1:121,2\n*E\n"})
public final class c implements com.disney.wdpro.hawkeye.headless.api.orchestrator.b {
    private static final int MAX_CONNECTED_DEVICES = 5;

    @NotNull
    private List<a> _hawkeyeOrchestratorCache;

    @NotNull
    private final bt.c agtLogger;
    private final long bandConnectionKeepAliveTimeout;

    @NotNull
    private Map<UUID, f2> disconnectionJobs;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl", f = "HawkeyeDeviceOrchestratorCacheManager.kt", i = {0, 0}, l = {55}, m = "addOrchestratorToCache", n = {"orchestrator", "apiScope"}, s = {"L$0", "L$1"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.d(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", StringUtils.EMPTY, "count", StringUtils.EMPTY}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl$addOrchestratorToCache$3", f = "HawkeyeDeviceOrchestratorCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0051c extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ p0 $apiScope;
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.api.orchestrator.a $orchestrator;
        /* synthetic */ int I$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.c$c$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.HawkeyeDeviceOrchestratorCacheManagerImpl$addOrchestratorToCache$3$1", f = "HawkeyeDeviceOrchestratorCacheManager.kt", i = {0, 1}, l = {62, 65}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ com.disney.wdpro.hawkeye.headless.api.orchestrator.a $orchestrator;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ c this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
                this.$orchestrator = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.$orchestrator, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0075, code lost:
            
                if (r8.b(r2, r7) == r1) goto L17;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                long j = this.this$0.bandConnectionKeepAliveTimeout;
                this.L$0 = p0Var;
                this.label = 1;
                if (z0.b(j, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
                if (q0.i(p0Var)) {
                    this.this$0.agtLogger.a(new bt.b.OrchestratorConnectionEvent("Removing Orchestrator: " + this.$orchestrator.m().getId()));
                    c cVar = this.this$0;
                    com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar = this.$orchestrator;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.label = 2;
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0051c(com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar, p0 p0Var, Continuation<? super C0051c> continuation) {
            super(2, continuation);
            this.$orchestrator = aVar;
            this.$apiScope = p0Var;
        }

        public final Object a(int i, Continuation<? super Unit> continuation) {
            return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0051c c0051c = c.this.new C0051c(this.$orchestrator, this.$apiScope, continuation);
            c0051c.I$0 = ((Number) obj).intValue();
            return c0051c;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (i == 0) {
                c.this.disconnectionJobs.put(this.$orchestrator.m().getId(), i.d(this.$apiScope, (CoroutineContext) null, (r0) null, new a(c.this, this.$orchestrator, null), 3, (Object) null));
            } else {
                c.this.agtLogger.a(new bt.b.OrchestratorConnectionEvent("Cancelling Disconnection Job for: " + this.$orchestrator.m().getId()));
                f2 f2Var = (f2) c.this.disconnectionJobs.get(this.$orchestrator.m().getId());
                if (f2Var != null) {
                    f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public c(@NotNull bt.c cVar, long j) {
        Intrinsics.checkNotNullParameter(cVar, "agtLogger");
        this.agtLogger = cVar;
        this.bandConnectionKeepAliveTimeout = j;
        this._hawkeyeOrchestratorCache = new ArrayList();
        this.disconnectionJobs = new LinkedHashMap();
    }

    private final List<a> h() {
        return this._hawkeyeOrchestratorCache;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.b
    @Nullable
    public Object a(@NotNull UUID uuid, @NotNull Continuation<? super a> continuation) {
        for (Object obj : h()) {
            if (Intrinsics.areEqual(((a) obj).m().getId(), uuid)) {
                return obj;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.b
    @Nullable
    public Object b(@NotNull a aVar, @NotNull Continuation<? super Unit> continuation) {
        this.agtLogger.a(new bt.b.OrchestratorConnectionEvent("Removing orchestrator: " + aVar.m().getId()));
        this._hawkeyeOrchestratorCache.remove(aVar);
        Object objR = aVar.r(continuation);
        return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.b
    @Nullable
    public Object c(@NotNull String str, @NotNull Continuation<? super a> continuation) {
        for (Object obj : h()) {
            if (Intrinsics.areEqual(((a) obj).c().getAddress(), str)) {
                return obj;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.b
    @Nullable
    public Object d(@NotNull a aVar, @NotNull p0 p0Var, @NotNull Continuation<? super Unit> continuation) {
        b bVar;
        Object next;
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
        Object obj = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator<T> it = h().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((a) next).m().getId(), aVar.m().getId()));
            if (next == null) {
                if (this._hawkeyeOrchestratorCache.size() == 5) {
                    a aVar2 = this._hawkeyeOrchestratorCache.get(0);
                    bVar.L$0 = aVar;
                    bVar.L$1 = p0Var;
                    bVar.label = 1;
                    if (b(aVar2, bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p0Var = (p0) bVar.L$1;
        aVar = (a) bVar.L$0;
        ResultKt.throwOnFailure(obj);
        this._hawkeyeOrchestratorCache.add(aVar);
        this.agtLogger.a(new bt.b.OrchestratorConnectionEvent("Adding orchestrator: " + aVar.m().getId()));
        k.P(k.U(aVar.s(), new C0051c(aVar, p0Var, null)), p0Var);
        return Unit.INSTANCE;
    }
}
