package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
class f0 {
    private final xf0.c a;
    private final o1 b;
    private final xf0.d<xf0.e> c;
    private final xf0.f d;
    private final ConnectionInformationState e;
    private final n1.a f;
    private final xf0.h g;
    private final o1.b h;
    private final o1.a i;
    private final x1 j;
    private final boolean k;
    private final List<WeakReference<f1>> l = new ArrayList();
    private final k0 m = new k0();
    private final AtomicBoolean n;
    private final AtomicBoolean o;
    private final AtomicBoolean p;
    private final AtomicReference<xf0.e> q;
    private final AtomicReference<LDContext> r;
    private final AtomicReference<Boolean> s;
    private final tf0.c t;
    private volatile boolean u;

    class a implements xf0.b<Boolean> {
        final /* synthetic */ xf0.b a;

        a(xf0.b bVar) {
            this.a = bVar;
        }

        @Override // xf0.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            f0.this.u = true;
            f0 f0Var = f0.this;
            f0Var.n(f0Var.e.d());
            this.a.onSuccess(null);
        }

        @Override // xf0.b
        public void onError(Throwable th) {
            f0 f0Var = f0.this;
            f0Var.m(f0Var.e.d(), th);
            this.a.onSuccess(null);
        }
    }

    class b implements xf0.b<String> {
        final /* synthetic */ tf0.c a;
        final /* synthetic */ xf0.b b;
        final /* synthetic */ xf0.f c;
        final /* synthetic */ LDContext d;

        b(tf0.c cVar, xf0.b bVar, xf0.f fVar, LDContext lDContext) {
            this.a = cVar;
            this.b = bVar;
            this.c = fVar;
            this.d = lDContext;
        }

        @Override // xf0.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            try {
                this.c.d(this.d, EnvironmentData.a(str).b());
                this.b.onSuccess(Boolean.TRUE);
            } catch (Exception e) {
                this.a.b("Received invalid JSON flag data: {}", str);
                this.b.onError(new LDFailure("Invalid JSON received from flags endpoint", e, LDFailure.a.INVALID_RESPONSE_BODY));
            }
        }

        @Override // xf0.b
        public void onError(Throwable th) {
            this.a.h("Error when attempting to get flag data: [{}] [{}]: {}", i1.h(this.d), this.d, tf0.e.b(th));
            this.b.onError(th);
        }
    }

    private class c implements xf0.f {
        private final i0 a;

        c(i0 i0Var) {
            this.a = i0Var;
        }

        @Override // xf0.f
        public void a(LDContext lDContext, DataModel$Flag dataModel$Flag) {
            this.a.l(lDContext, dataModel$Flag);
        }

        @Override // xf0.f
        public void b() {
            f0.this.k();
            c(ConnectionInformation.ConnectionMode.SHUTDOWN, null);
        }

        @Override // xf0.f
        public void c(ConnectionInformation.ConnectionMode connectionMode, Throwable th) {
            if (th == null) {
                f0.this.n(connectionMode);
            } else {
                f0.this.m(connectionMode, th);
            }
        }

        @Override // xf0.f
        public void d(LDContext lDContext, Map<String, DataModel$Flag> map) {
            this.a.f(lDContext, EnvironmentData.e(map));
        }
    }

    f0(xf0.c cVar, xf0.d<xf0.e> dVar, xf0.h hVar, i0 i0Var, n1.a aVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.n = atomicBoolean;
        this.o = new AtomicBoolean();
        this.p = new AtomicBoolean();
        this.q = new AtomicReference<>();
        AtomicReference<LDContext> atomicReference = new AtomicReference<>();
        this.r = atomicReference;
        this.s = new AtomicReference<>();
        this.u = false;
        this.a = cVar;
        this.c = dVar;
        this.d = new c(i0Var);
        o1 o1VarS = s.o(cVar).s();
        this.b = o1VarS;
        this.g = hVar;
        this.f = aVar;
        this.j = s.o(cVar).t();
        this.t = cVar.a();
        atomicReference.set(cVar.f());
        atomicBoolean.set(cVar.l());
        c1 c1VarB = cVar.b();
        this.e = new ConnectionInformationState();
        i();
        this.k = c1VarB.i();
        o1.a aVar2 = new o1.a() { // from class: com.launchdarkly.sdk.android.d0
            @Override // com.launchdarkly.sdk.android.o1.a
            public final void onConnectivityChanged(boolean z) {
                f0.b(this.a, z);
            }
        };
        this.i = aVar2;
        o1VarS.N1(aVar2);
        o1.b bVar = new o1.b() { // from class: com.launchdarkly.sdk.android.e0
            @Override // com.launchdarkly.sdk.android.o1.b
            public final void a(boolean z) {
                f0.a(this.a, z);
            }
        };
        this.h = bVar;
        o1VarS.d1(bVar);
    }

    public static /* synthetic */ void a(f0 f0Var, boolean z) {
        xf0.e eVar = f0Var.q.get();
        if (eVar == null || eVar.b(!z, f0Var.r.get())) {
            f0Var.o(true, i1.f());
        }
    }

    public static /* synthetic */ void b(f0 f0Var, boolean z) {
        f0Var.getClass();
        f0Var.o(false, i1.f());
    }

    static void h(m0 m0Var, LDContext lDContext, xf0.f fVar, xf0.b<Boolean> bVar, tf0.c cVar) {
        m0Var.n1(lDContext, new b(cVar, bVar, fVar, lDContext));
    }

    private void i() {
        n1.b bVarA = this.f.a();
        Long l = bVarA.a;
        Long l2 = bVarA.b;
        ConnectionInformationState connectionInformationState = this.e;
        if (l == null || l.longValue() == 0) {
            l = null;
        }
        connectionInformationState.h(l);
        ConnectionInformationState connectionInformationState2 = this.e;
        if (l2 == null || l2.longValue() == 0) {
            l2 = null;
        }
        connectionInformationState2.f(l2);
        this.e.g(bVarA.c);
    }

    private synchronized void j(ConnectionInformation connectionInformation) {
        this.f.f(new n1.b(connectionInformation.b(), connectionInformation.a(), connectionInformation.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(ConnectionInformation.ConnectionMode connectionMode, Throwable th) {
        LDFailure lDFailure;
        if (th != null) {
            lDFailure = th instanceof LDFailure ? (LDFailure) th : new LDFailure("Unknown failure", th, LDFailure.a.UNKNOWN_ERROR);
        } else {
            lDFailure = null;
        }
        this.e.e(connectionMode);
        this.e.f(Long.valueOf(System.currentTimeMillis()));
        this.e.g(lDFailure);
        try {
            j(this.e);
        } catch (Exception e) {
            i1.c(this.t, e, "Error saving connection information", new Object[0]);
        }
        p(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(ConnectionInformation.ConnectionMode connectionMode) {
        boolean z;
        boolean z2 = true;
        if (this.e.d() != connectionMode) {
            this.e.e(connectionMode);
            z = true;
        } else {
            z = false;
        }
        if (connectionMode.isConnectionActive()) {
            this.e.h(Long.valueOf(System.currentTimeMillis()));
        } else {
            z2 = z;
        }
        if (z2) {
            try {
                j(this.e);
            } catch (Exception e) {
                i1.c(this.t, e, "Error saving connection information", new Object[0]);
            }
            p(this.e);
        }
    }

    private synchronized boolean o(boolean z, xf0.b<Void> bVar) {
        boolean z2;
        xf0.e andSet;
        try {
            if (!this.o.get()) {
                return false;
            }
            boolean z3 = this.n.get();
            boolean zR1 = this.b.R1();
            boolean zV0 = this.b.v0();
            boolean z4 = !zV0;
            LDContext lDContext = this.r.get();
            this.g.setOffline(z3 || !zR1);
            this.g.o1(z4);
            if (z3) {
                this.t.a("Initialized in offline mode");
                this.u = true;
                this.d.c(ConnectionInformation.ConnectionMode.SET_OFFLINE, null);
            } else {
                if (zR1) {
                    if (zV0 || !this.k) {
                        z2 = true;
                    } else {
                        this.d.c(ConnectionInformation.ConnectionMode.BACKGROUND_DISABLED, null);
                    }
                    if (z && (andSet = this.q.getAndSet(null)) != null) {
                        this.t.a("Stopping current data source");
                        andSet.a(i1.f());
                    }
                    if (z2 && this.q.get() == null) {
                        this.t.b("Creating data source (background={})", Boolean.valueOf(z4));
                        xf0.e eVarB = this.c.b(s.m(this.a, this.d, lDContext, z4, this.s.get()));
                        this.q.set(eVarB);
                        this.s.set(Boolean.valueOf(z4));
                        eVarB.c(new a(bVar));
                        return true;
                    }
                    bVar.onSuccess(null);
                    return false;
                }
                this.d.c(ConnectionInformation.ConnectionMode.OFFLINE, null);
            }
            z2 = false;
            z = true;
            if (z) {
                this.t.a("Stopping current data source");
                andSet.a(i1.f());
            }
            if (z2) {
                this.t.b("Creating data source (background={})", Boolean.valueOf(z4));
                xf0.e eVarB2 = this.c.b(s.m(this.a, this.d, lDContext, z4, this.s.get()));
                this.q.set(eVarB2);
                this.s.set(Boolean.valueOf(z4));
                eVarB2.c(new a(bVar));
                return true;
            }
            bVar.onSuccess(null);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void p(final ConnectionInformation connectionInformation) {
        synchronized (this.l) {
            try {
                Iterator<WeakReference<f1>> it = this.l.iterator();
                while (it.hasNext()) {
                    final f1 f1Var = it.next().get();
                    if (f1Var == null) {
                        it.remove();
                    } else {
                        this.j.M1(new Runnable() { // from class: com.launchdarkly.sdk.android.c0
                            @Override // java.lang.Runnable
                            public final void run() {
                                f1Var.a(connectionInformation);
                            }
                        }, 0L);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k() {
        if (this.p.getAndSet(true)) {
            return;
        }
        xf0.e andSet = this.q.getAndSet(null);
        if (andSet != null) {
            andSet.a(i1.f());
        }
        this.b.W(this.h);
        this.b.s0(this.i);
    }

    synchronized boolean l(xf0.b<Void> bVar) {
        if (!this.p.get() && !this.o.getAndSet(true)) {
            this.u = false;
            return o(true, bVar);
        }
        return false;
    }
}
