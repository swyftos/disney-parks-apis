package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JH\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t2\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/e;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/d;", "Lbt/c;", "agtLogger", StringUtils.EMPTY, "timeOutMillis", "<init>", "(Lbt/c;J)V", "T", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "agtPeripheral", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", StringUtils.EMPTY, "onConnectionSuccess", "Lwt/a;", "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/e;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/h;", "deviceReadinessObserver", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/h;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/k;", "timeoutMillis", "J", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements d {

    @NotNull
    private final h deviceReadinessObserver;
    private final long timeoutMillis;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithNoRetryStrategy", f = "ConnectionRetryStrategies.kt", i = {0, 0, 1, 1, 1}, l = {88, 91}, m = "waitForConnection", n = {"agtPeripheral", "onConnectionSuccess", "agtPeripheral", "onConnectionSuccess", "deviceReadinessState"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class a<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.a(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.ConnectionWithNoRetryStrategy$waitForConnection$deviceReadinessState$1", f = "ConnectionRetryStrategies.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super g>, Object> {
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.agt.e $agtPeripheral;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.disney.wdpro.hawkeye.headless.agt.e eVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$agtPeripheral = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(this.$agtPeripheral, continuation);
        }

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
            h hVar = e.this.deviceReadinessObserver;
            com.disney.wdpro.hawkeye.headless.agt.e eVar = this.$agtPeripheral;
            this.label = 1;
            Object objB = hVar.b(eVar, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        public final Object invoke(p0 p0Var, Continuation<? super g> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e(@NotNull bt.c cVar, long j) {
        Intrinsics.checkNotNullParameter(cVar, "agtLogger");
        this.deviceReadinessObserver = new h(cVar);
        this.timeoutMillis = k.a(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r10 == r1) goto L23;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object a(@NotNull com.disney.wdpro.hawkeye.headless.agt.e eVar, @NotNull Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super wt.a<? extends T>> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objE = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            long j = this.timeoutMillis;
            b bVar = new b(eVar, null);
            aVar.L$0 = eVar;
            aVar.L$1 = function2;
            aVar.label = 1;
            objE = m3.e(j, bVar, aVar);
            if (objE != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            function2 = (Function2) aVar.L$1;
            eVar = (com.disney.wdpro.hawkeye.headless.agt.e) aVar.L$0;
            ResultKt.throwOnFailure(objE);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objE);
        }
        return new wt.a.Success(objE);
        g gVar = (g) objE;
        if (!c.b(gVar)) {
            return new wt.a.Failure(new com.disney.wdpro.hawkeye.headless.api.a("We couldn't connect to the device, state ended in: " + gVar));
        }
        aVar.L$0 = SpillingKt.nullOutSpilledVariable(eVar);
        aVar.L$1 = SpillingKt.nullOutSpilledVariable(function2);
        aVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
        aVar.label = 2;
        objE = function2.invoke(eVar, aVar);
    }
}
