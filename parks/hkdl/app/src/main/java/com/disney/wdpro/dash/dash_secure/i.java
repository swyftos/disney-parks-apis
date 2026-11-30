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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/i;", "Lcom/disney/wdpro/dash/dash_secure/h;", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lcom/disney/wdpro/dash/dash_secure/c;", "dashSecureFactory", "Lcom/squareup/otto/Bus;", "bus", "Lbl0/a;", "Lfp/i;", "sessionSyncRegistration", "<init>", "(Lkotlinx/coroutines/l0;Lcom/disney/wdpro/dash/dash_secure/c;Lcom/squareup/otto/Bus;Lbl0/a;)V", "", "isAuthenticated", "", "c", "(Z)V", "Lcom/disney/wdpro/commons/monitor/v$c;", "event", "onNetworkReachabilityEvent", "(Lcom/disney/wdpro/commons/monitor/v$c;)V", "e", "()V", "Lcom/disney/wdpro/dash/dash_secure/g;", "listener", "a", "(Lcom/disney/wdpro/dash/dash_secure/g;)Z", "b", "(Lcom/disney/wdpro/dash/dash_secure/g;)V", "d", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/dash/dash_secure/c;", "Lcom/squareup/otto/Bus;", "Lbl0/a;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lkotlinx/coroutines/p0;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements h {
    private final Bus bus;
    private final l0 coroutineDispatcher;
    private final p0 coroutineScope;
    private final c dashSecureFactory;
    private final bl0.a<fp.i> sessionSyncRegistration;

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
            a aVar = i.this.new a(this.$event, continuation);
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
            i iVar = i.this;
            com.disney.wdpro.commons.monitor.v.c cVar = this.$event;
            synchronized (p0Var) {
                try {
                    ln0.w wVarF = iVar.dashSecureFactory.f();
                    if (wVarF != null) {
                        if (cVar.b()) {
                            wVarF.M();
                            if (!wVarF.M()) {
                                wVarF.j0();
                            }
                        } else {
                            wVarF.k0();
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
            return i.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            i.this.e();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public i(l0 l0Var, c cVar, Bus bus, bl0.a<fp.i> aVar) {
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(cVar, "dashSecureFactory");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(aVar, "sessionSyncRegistration");
        this.coroutineDispatcher = l0Var;
        this.dashSecureFactory = cVar;
        this.bus = bus;
        this.sessionSyncRegistration = aVar;
        this.coroutineScope = q0.a(b3.b((f2) null, 1, (Object) null));
    }

    @Override // com.disney.wdpro.dash.dash_secure.h
    public boolean a(g listener) {
        boolean zE;
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            this.dashSecureFactory.a(listener);
            zE = this.dashSecureFactory.e();
        }
        return zE;
    }

    @Override // com.disney.wdpro.dash.dash_secure.h
    public void b(g listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            this.dashSecureFactory.b(listener);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.h
    public void c(boolean isAuthenticated) {
        this.bus.register(this);
        if (isAuthenticated) {
            kotlinx.coroutines.i.d(this.coroutineScope, this.coroutineDispatcher, (r0) null, new b(null), 2, (Object) null);
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.h
    public void d() {
        synchronized (this) {
            ((fp.i) this.sessionSyncRegistration.get()).d();
            this.dashSecureFactory.d();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.h
    public void e() {
        synchronized (this) {
            try {
                this.dashSecureFactory.e();
                if (this.dashSecureFactory.e()) {
                    this.dashSecureFactory.g();
                } else {
                    this.dashSecureFactory.c();
                }
                if (this.dashSecureFactory.e()) {
                    ((fp.i) this.sessionSyncRegistration.get()).c();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Subscribe
    public final void onNetworkReachabilityEvent(com.disney.wdpro.commons.monitor.v.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.b();
        kotlinx.coroutines.i.d(this.coroutineScope, this.coroutineDispatcher, (r0) null, new a(event, null), 2, (Object) null);
    }
}
