package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJH\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\n2\u0006\u0010\f\u001a\u00020\u000b2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\n2\u0006\u0010\f\u001a\u00020\u000b2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0096@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/f;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/d;", "Lzt/a$b;", "retries", "", "timeoutMillis", "Lpt/c;", "agtLogger", "<init>", "(IJLpt/c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "T", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "agtPeripheral", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onConnectionSuccess", "Lju/a;", "e", "(Lcom/disney/wdpro/hawkeye/headless/agt/e;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "I", "Lpt/c;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/k;", "J", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/h;", "deviceReadinessObserver", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/h;", "", "retryCounter", "Companion", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d {
    private static final long CONNECTION_RETRY_DELAY_SECONDS = 5;

    @NotNull
    private final pt.c agtLogger;

    @NotNull
    private final h deviceReadinessObserver;
    private final int retries;
    private int retryCounter;
    private final long timeoutMillis;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy", f = "ConnectionRetryStrategies.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4}, l = {140, 143, 145, 148, 150}, m = "retryConnection", n = {"agtPeripheral", "onConnectionSuccess", "agtPeripheral", "onConnectionSuccess", "agtPeripheral", "onConnectionSuccess", "agtPeripheral", "onConnectionSuccess", "deviceReadinessState", "agtPeripheral", "onConnectionSuccess", "deviceReadinessState"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class b<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return f.this.e(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy", f = "ConnectionRetryStrategies.kt", i = {0, 0}, l = {115}, m = "waitForConnection", n = {"agtPeripheral", "onConnectionSuccess"}, s = {"L$0", "L$1"}, v = 1)
    static final class c<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return f.this.a(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "Lju/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithRetriesStrategy$waitForConnection$2", f = "ConnectionRetryStrategies.kt", i = {1, 2}, l = {117, 120, RecyclerViewConstants.SELECTED_PASSES_SECTION}, m = "invokeSuspend", n = {"deviceReadinessState", "deviceReadinessState"}, s = {"L$0", "L$0"}, v = 1)
    static final class d<T> extends SuspendLambda implements Function2<p0, Continuation<? super ju.a<? extends T>>, Object> {
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.agt.e $agtPeripheral;
        final /* synthetic */ Function2<com.disney.wdpro.hawkeye.headless.agt.e, Continuation<? super T>, Object> $onConnectionSuccess;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(com.disney.wdpro.hawkeye.headless.agt.e eVar, Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$agtPeripheral = eVar;
            this.$onConnectionSuccess = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new d(this.$agtPeripheral, this.$onConnectionSuccess, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
        
            if (r6 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
        
            if (r6 == r0) goto L24;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h hVar = f.this.deviceReadinessObserver;
                com.disney.wdpro.hawkeye.headless.agt.e eVar = this.$agtPeripheral;
                this.label = 1;
                obj = hVar.b(eVar, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return new ju.a.Success(obj);
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (ju.a) obj;
            }
            ResultKt.throwOnFailure(obj);
            g gVar = (g) obj;
            if (com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.c.b(gVar)) {
                Function2<com.disney.wdpro.hawkeye.headless.agt.e, Continuation<? super T>, Object> function2 = this.$onConnectionSuccess;
                com.disney.wdpro.hawkeye.headless.agt.e eVar2 = this.$agtPeripheral;
                this.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
                this.label = 2;
                obj = function2.invoke(eVar2, this);
            } else {
                f.this.agtLogger.a(new pt.b.RetryStrategyEvent("Connection failed, retrying..."));
                f fVar = f.this;
                com.disney.wdpro.hawkeye.headless.agt.e eVar3 = this.$agtPeripheral;
                Function2<com.disney.wdpro.hawkeye.headless.agt.e, Continuation<? super T>, Object> function3 = this.$onConnectionSuccess;
                this.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
                this.label = 3;
                obj = fVar.e(eVar3, function3, this);
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ju.a<? extends T>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ f(int i, long j, pt.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x010d A[PHI: r13 r14 r15
  0x010d: PHI (r13v5 kotlin.jvm.functions.Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object>) = 
  (r13v4 kotlin.jvm.functions.Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object>)
  (r13v12 kotlin.jvm.functions.Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object>)
 binds: [B:35:0x010a, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r14v5 com.disney.wdpro.hawkeye.headless.agt.e) = (r14v4 com.disney.wdpro.hawkeye.headless.agt.e), (r14v11 com.disney.wdpro.hawkeye.headless.agt.e) binds: [B:35:0x010a, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r15v12 java.lang.Object) = (r15v11 java.lang.Object), (r15v1 java.lang.Object) binds: [B:35:0x010a, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0115  */
    /* JADX WARN: Code duplicated, block: B:44:0x0136  */
    /* JADX WARN: Code duplicated, block: B:47:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x012d, code lost:
    
        if (r15 == r1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object e(com.disney.wdpro.hawkeye.headless.agt.e eVar, Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super ju.a<? extends T>> continuation) {
        b bVar;
        com.disney.wdpro.hawkeye.headless.agt.e eVar2;
        Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super Continuation<? super T>, ? extends Object> function3;
        g gVar;
        Object objE;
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
        Object objB = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            this.agtLogger.a(new pt.b.RetryStrategyEvent("Retries left: " + this.retryCounter));
            int i3 = this.retryCounter;
            if (i3 == 0) {
                return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.a("Maximum connection retries achieved. Retried " + this.retries + " times"));
            }
            this.retryCounter = i3 - 1;
            long duration = DurationKt.toDuration(CONNECTION_RETRY_DELAY_SECONDS, DurationUnit.SECONDS);
            bVar.L$0 = eVar;
            bVar.L$1 = function2;
            bVar.label = 1;
            if (z0.c(duration, bVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            function2 = (Function2) bVar.L$1;
            eVar = (com.disney.wdpro.hawkeye.headless.agt.e) bVar.L$0;
            ResultKt.throwOnFailure(objB);
        } else {
            if (i2 == 2) {
                function3 = (Function2) bVar.L$1;
                eVar2 = (com.disney.wdpro.hawkeye.headless.agt.e) bVar.L$0;
                ResultKt.throwOnFailure(objB);
                h hVar = this.deviceReadinessObserver;
                bVar.L$0 = eVar2;
                bVar.L$1 = function3;
                bVar.label = 3;
                objB = hVar.b(eVar2, bVar);
                if (objB != coroutine_suspended) {
                    gVar = (g) objB;
                    if (com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.c.b(gVar)) {
                        bVar.L$0 = SpillingKt.nullOutSpilledVariable(eVar2);
                        bVar.L$1 = SpillingKt.nullOutSpilledVariable(function3);
                        bVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                        bVar.label = 4;
                        objB = function3.invoke(eVar2, bVar);
                    } else {
                        bVar.L$0 = SpillingKt.nullOutSpilledVariable(eVar2);
                        bVar.L$1 = SpillingKt.nullOutSpilledVariable(function3);
                        bVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                        bVar.label = 5;
                        objE = e(eVar2, function3, bVar);
                        if (objE != coroutine_suspended) {
                            return objE;
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                function3 = (Function2) bVar.L$1;
                eVar2 = (com.disney.wdpro.hawkeye.headless.agt.e) bVar.L$0;
                ResultKt.throwOnFailure(objB);
                gVar = (g) objB;
                if (com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.c.b(gVar)) {
                    bVar.L$0 = SpillingKt.nullOutSpilledVariable(eVar2);
                    bVar.L$1 = SpillingKt.nullOutSpilledVariable(function3);
                    bVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                    bVar.label = 4;
                    objB = function3.invoke(eVar2, bVar);
                } else {
                    bVar.L$0 = SpillingKt.nullOutSpilledVariable(eVar2);
                    bVar.L$1 = SpillingKt.nullOutSpilledVariable(function3);
                    bVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                    bVar.label = 5;
                    objE = e(eVar2, function3, bVar);
                    if (objE != coroutine_suspended) {
                        return objE;
                    }
                }
                return coroutine_suspended;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
                return objB;
            }
            ResultKt.throwOnFailure(objB);
        }
        return new ju.a.Success(objB);
        this.agtLogger.a(new pt.b.RetryStrategyEvent("Attempting to connect again"));
        bVar.L$0 = eVar;
        bVar.L$1 = function2;
        bVar.label = 2;
        if (eVar.z(bVar) != coroutine_suspended) {
            Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super Continuation<? super T>, ? extends Object> function4 = function2;
            eVar2 = eVar;
            function3 = function4;
            h hVar2 = this.deviceReadinessObserver;
            bVar.L$0 = eVar2;
            bVar.L$1 = function3;
            bVar.label = 3;
            objB = hVar2.b(eVar2, bVar);
            if (objB != coroutine_suspended) {
                gVar = (g) objB;
                if (com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.c.b(gVar)) {
                    bVar.L$0 = SpillingKt.nullOutSpilledVariable(eVar2);
                    bVar.L$1 = SpillingKt.nullOutSpilledVariable(function3);
                    bVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                    bVar.label = 4;
                    objB = function3.invoke(eVar2, bVar);
                } else {
                    bVar.L$0 = SpillingKt.nullOutSpilledVariable(eVar2);
                    bVar.L$1 = SpillingKt.nullOutSpilledVariable(function3);
                    bVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                    bVar.label = 5;
                    objE = e(eVar2, function3, bVar);
                    if (objE != coroutine_suspended) {
                        return objE;
                    }
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d
    @Nullable
    public <T> Object a(@NotNull com.disney.wdpro.hawkeye.headless.agt.e eVar, @NotNull Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super ju.a<? extends T>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objE = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            long j = this.timeoutMillis;
            d dVar = new d(eVar, function2, null);
            cVar.L$0 = SpillingKt.nullOutSpilledVariable(eVar);
            cVar.L$1 = SpillingKt.nullOutSpilledVariable(function2);
            cVar.label = 1;
            objE = m3.e(j, dVar, cVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        ju.a aVar = (ju.a) objE;
        return aVar == null ? new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.a(null, 1, null)) : aVar;
    }

    private f(int i, long j, pt.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "agtLogger");
        this.retries = i;
        this.agtLogger = cVar;
        this.timeoutMillis = k.a(j);
        this.deviceReadinessObserver = new h(cVar);
        this.retryCounter = i;
    }
}
