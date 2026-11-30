package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import com.disney.wdpro.hawkeye.headless.ble.m;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/h;", StringUtils.EMPTY, "Lbt/c;", "agtLogger", "<init>", "(Lbt/c;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "agtPeripheral", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;", "b", "(Lcom/disney/wdpro/hawkeye/headless/agt/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbt/c;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class h {

    @NotNull
    private final bt.c agtLogger;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lot/a;", "connectionState", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "bondState", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;", "<anonymous>", "(Lot/a;Lcom/disney/wdpro/hawkeye/headless/ble/m;)Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$2", f = "ConnectionRetryStrategies.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function3<ot.a, m, Continuation<? super ConnectionData>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ot.a aVar, m mVar, Continuation<? super ConnectionData> continuation) {
            a aVar2 = new a(continuation);
            aVar2.L$0 = aVar;
            aVar2.L$1 = mVar;
            return aVar2.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            ot.a aVar = (ot.a) this.L$0;
            m mVar = (m) this.L$1;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new ConnectionData(mVar, aVar);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;", "connectionData", "Lct/a;", "operatingStatus", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/a;Lct/a;)Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$3", f = "ConnectionRetryStrategies.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function3<ConnectionData, ct.a, Continuation<? super g>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ConnectionData connectionData, ct.a aVar, Continuation<? super g> continuation) {
            b bVar = new b(continuation);
            bVar.L$0 = connectionData;
            bVar.L$1 = aVar;
            return bVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            ConnectionData connectionData = (ConnectionData) this.L$0;
            ct.a aVar = (ct.a) this.L$1;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new g(connectionData, aVar);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;", "it", StringUtils.EMPTY, "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.DeviceReadinessObserver$observe$4", f = "ConnectionRetryStrategies.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<g, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(g gVar, Continuation<? super Boolean> continuation) {
            return create(gVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = h.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            g gVar = (g) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            m bondingState = gVar.getConnectionData().getBondingState();
            ot.a connectionState = gVar.getConnectionData().getConnectionState();
            ct.a operatingStatus = gVar.getOperatingStatus();
            h.this.agtLogger.a(new bt.b.RetryStrategyEvent("Waiting for band to be ready, current state is: " + gVar));
            return Boxing.boxBoolean(((connectionState instanceof ot.a.C0107a) && operatingStatus == ct.a.READY_FOR_OPERATION) || ((connectionState instanceof ot.a.Disconnected) && ((ot.a.Disconnected) connectionState).getStatus() != null) || bondingState == m.BondingCancelled);
        }
    }

    public h(@NotNull bt.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "agtLogger");
        this.agtLogger = cVar;
    }

    @Nullable
    public final Object b(@NotNull com.disney.wdpro.hawkeye.headless.agt.e eVar, @NotNull Continuation<? super g> continuation) {
        return zm0.k.E(zm0.k.L(zm0.k.L(eVar.E(), eVar.D(), new a(null)), eVar.J(), new b(null)), new c(null), continuation);
    }
}
