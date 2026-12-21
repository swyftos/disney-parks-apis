package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: OrchestratorConnectionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/OrchestratorConnectionManagerImpl;", "", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionManagerConfig;", "config", "Lkotlinx/coroutines/flow/Flow;", "", "connectionSubscriptions", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionManagerConfig;Lkotlinx/coroutines/flow/Flow;)V", "Lkotlinx/coroutines/CoroutineScope;", "subscribersScope", "subscribe", "(Lkotlinx/coroutines/CoroutineScope;)V", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionManagerConfig;", "getConfig", "()Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/ConnectionManagerConfig;", "Lkotlinx/coroutines/flow/Flow;", "getConnectionSubscriptions", "()Lkotlinx/coroutines/flow/Flow;", "", "registeredScopes", "Ljava/util/List;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrchestratorConnectionManagerImpl {
    private final ConnectionManagerConfig config;
    private final Flow<Unit> connectionSubscriptions;
    private final List<CoroutineScope> registeredScopes;

    public OrchestratorConnectionManagerImpl(ConnectionManagerConfig config, Flow<Unit> connectionSubscriptions) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(connectionSubscriptions, "connectionSubscriptions");
        this.config = config;
        this.connectionSubscriptions = connectionSubscriptions;
        this.registeredScopes = new ArrayList();
    }

    public final Flow<Unit> getConnectionSubscriptions() {
        return this.connectionSubscriptions;
    }

    public void subscribe(final CoroutineScope subscribersScope) {
        Intrinsics.checkNotNullParameter(subscribersScope, "subscribersScope");
        if (this.registeredScopes.contains(subscribersScope) || !CoroutineScopeKt.isActive(subscribersScope)) {
            return;
        }
        this.registeredScopes.add(subscribersScope);
        BuildersKt.launch$default(subscribersScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null).invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.OrchestratorConnectionManagerImpl.subscribe.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                OrchestratorConnectionManagerImpl.this.registeredScopes.remove(subscribersScope);
            }
        });
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.OrchestratorConnectionManagerImpl$subscribe$1, reason: invalid class name */
    /* JADX INFO: compiled from: OrchestratorConnectionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.OrchestratorConnectionManagerImpl$subscribe$1", f = "OrchestratorConnectionManager.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrchestratorConnectionManagerImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Unit> connectionSubscriptions = OrchestratorConnectionManagerImpl.this.getConnectionSubscriptions();
                FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.OrchestratorConnectionManagerImpl.subscribe.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (connectionSubscriptions.collect(flowCollector, this) == coroutine_suspended) {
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
}
