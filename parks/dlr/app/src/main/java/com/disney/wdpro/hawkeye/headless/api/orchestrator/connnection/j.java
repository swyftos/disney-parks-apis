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
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/j;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/b;", "config", "Lzm0/i;", StringUtils.EMPTY, "connectionSubscriptions", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/b;Lzm0/i;)V", "Lkotlinx/coroutines/p0;", "subscribersScope", "c", "(Lkotlinx/coroutines/p0;)V", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/b;", "getConfig", "()Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/b;", "Lzm0/i;", "b", "()Lzm0/i;", StringUtils.EMPTY, "registeredScopes", "Ljava/util/List;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j {

    @NotNull
    private final ConnectionManagerConfig config;

    @NotNull
    private final zm0.i<Unit> connectionSubscriptions;

    @NotNull
    private final List<p0> registeredScopes;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.OrchestratorConnectionManagerImpl$subscribe$1", f = "OrchestratorConnectionManager.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.j$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class C0052a<T> implements zm0.j {
            public static final C0052a<T> INSTANCE = new C0052a<>();

            C0052a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.i<Unit> iVarB = j.this.b();
                zm0.j jVar = C0052a.INSTANCE;
                this.label = 1;
                if (iVarB.collect(jVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public j(@NotNull ConnectionManagerConfig connectionManagerConfig, @NotNull zm0.i<Unit> iVar) {
        Intrinsics.checkNotNullParameter(connectionManagerConfig, "config");
        Intrinsics.checkNotNullParameter(iVar, "connectionSubscriptions");
        this.config = connectionManagerConfig;
        this.connectionSubscriptions = iVar;
        this.registeredScopes = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(j jVar, p0 p0Var, Throwable th) {
        jVar.registeredScopes.remove(p0Var);
        return Unit.INSTANCE;
    }

    @NotNull
    public final zm0.i<Unit> b() {
        return this.connectionSubscriptions;
    }

    public void c(@NotNull final p0 subscribersScope) {
        Intrinsics.checkNotNullParameter(subscribersScope, "subscribersScope");
        if (this.registeredScopes.contains(subscribersScope) || !q0.i(subscribersScope)) {
            return;
        }
        this.registeredScopes.add(subscribersScope);
        kotlinx.coroutines.i.d(subscribersScope, (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null).invokeOnCompletion(new Function1() { // from class: com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.i
            public final Object invoke(Object obj) {
                return j.d(this.a, subscribersScope, (Throwable) obj);
            }
        });
    }
}
