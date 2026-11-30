package com.disney.wdpro.dash.dash_secure;

import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/l;", "Lcom/disney/wdpro/dash/dash_secure/k;", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lcom/disney/wdpro/dash/dash_secure/f;", "dashSecureFactory", "Lcom/squareup/otto/Bus;", "bus", "Lim0/a;", "Lcom/disney/wdpro/dash/couchbase/session_sync/i;", "sessionSyncRegistration", "<init>", "(Lkotlinx/coroutines/l0;Lcom/disney/wdpro/dash/dash_secure/f;Lcom/squareup/otto/Bus;Lim0/a;)V", "", "isAuthenticated", "", "b", "(Z)V", "Lcom/disney/wdpro/commons/monitor/v$c;", "event", "g", "(Lcom/disney/wdpro/commons/monitor/v$c;)V", "e", "()V", "Lcom/disney/wdpro/dash/dash_secure/j;", "listener", "a", "(Lcom/disney/wdpro/dash/dash_secure/j;)Z", "c", "(Lcom/disney/wdpro/dash/dash_secure/j;)V", "d", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/dash/dash_secure/f;", "Lcom/squareup/otto/Bus;", "Lim0/a;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l implements k {

    @NotNull
    private final Bus bus;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final p0 coroutineScope;

    @NotNull
    private final f dashSecureFactory;

    @NotNull
    private final im0.a<com.disney.wdpro.dash.couchbase.session_sync.i> sessionSyncRegistration;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.dash_secure.DashSecureManagerImpl$onNetworkReachabilityEvent$1", f = "DashSecureManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.disney.wdpro.commons.monitor.v.c $event;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.disney.wdpro.commons.monitor.v.c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$event = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = l.this.new a(this.$event, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            l lVar = l.this;
            com.disney.wdpro.commons.monitor.v.c cVar = this.$event;
            synchronized (p0Var) {
                try {
                    com.disney.wdpro.dash.couchbase.w wVarG = lVar.dashSecureFactory.g();
                    if (wVarG != null) {
                        if (cVar.b()) {
                            wVarG.M();
                            if (!wVarG.M()) {
                                wVarG.l0();
                            }
                        } else {
                            wVarG.m0();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.dash_secure.DashSecureManagerImpl$onStartup$1", f = "DashSecureManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return l.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            l.this.e();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public l(@NotNull l0 l0Var, @NotNull f fVar, @NotNull Bus bus, @NotNull im0.a<com.disney.wdpro.dash.couchbase.session_sync.i> aVar) {
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(fVar, "dashSecureFactory");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(aVar, "sessionSyncRegistration");
        this.coroutineDispatcher = l0Var;
        this.dashSecureFactory = fVar;
        this.bus = bus;
        this.sessionSyncRegistration = aVar;
        this.coroutineScope = q0.a(b3.b((f2) null, 1, (Object) null));
    }

    @Override // com.disney.wdpro.dash.dash_secure.k
    public boolean a(@NotNull j listener) {
        boolean zF;
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            this.dashSecureFactory.a(listener);
            zF = this.dashSecureFactory.f();
        }
        return zF;
    }

    @Override // com.disney.wdpro.dash.dash_secure.k
    public void b(boolean isAuthenticated) {
        this.bus.register(this);
        if (isAuthenticated) {
            kotlinx.coroutines.i.d(this.coroutineScope, this.coroutineDispatcher, (r0) null, new b(null), 2, (Object) null);
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.k
    public void c(@NotNull j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            this.dashSecureFactory.c(listener);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.k
    public void d() {
        synchronized (this) {
            ((com.disney.wdpro.dash.couchbase.session_sync.i) this.sessionSyncRegistration.get()).d();
            this.dashSecureFactory.e();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.k
    public void e() {
        synchronized (this) {
            try {
                this.dashSecureFactory.f();
                if (this.dashSecureFactory.f()) {
                    this.dashSecureFactory.h();
                } else {
                    this.dashSecureFactory.d();
                }
                if (this.dashSecureFactory.f()) {
                    ((com.disney.wdpro.dash.couchbase.session_sync.i) this.sessionSyncRegistration.get()).c();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Subscribe
    public final void g(@NotNull com.disney.wdpro.commons.monitor.v.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.b();
        kotlinx.coroutines.i.d(this.coroutineScope, this.coroutineDispatcher, (r0) null, new a(event, null), 2, (Object) null);
    }
}
