package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0808b<T extends IInterface> {
    private boolean A;
    private volatile X B;
    protected AtomicInteger C;
    private int a;
    private long b;
    private long c;
    private int d;
    private long e;
    private volatile String f;
    i0 g;
    private final Context h;
    private final Looper i;
    private final AbstractC0814h j;
    private final com.google.android.gms.common.e k;
    final Handler l;
    private final Object m;
    private final Object n;
    private IGmsServiceBroker o;
    protected c p;
    private IInterface q;
    private final ArrayList r;
    private U s;
    private int t;
    private final a u;
    private final InterfaceC0054b v;
    private final int w;
    private final String x;
    private volatile String y;
    private com.google.android.gms.common.b z;
    private static final com.google.android.gms.common.d[] E = new com.google.android.gms.common.d[0];
    public static final String[] D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface a {
        void G(Bundle bundle);

        void S(int i);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface InterfaceC0054b {
        void V(com.google.android.gms.common.b bVar);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$c */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface c {
        void a(com.google.android.gms.common.b bVar);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$d */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    protected class d implements c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.AbstractC0808b.c
        public final void a(com.google.android.gms.common.b bVar) {
            if (bVar.a0()) {
                AbstractC0808b abstractC0808b = AbstractC0808b.this;
                abstractC0808b.k(null, abstractC0808b.C());
            } else if (AbstractC0808b.this.v != null) {
                AbstractC0808b.this.v.V(bVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$e */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected AbstractC0808b(Context context, Looper looper, int i, a aVar, InterfaceC0054b interfaceC0054b, String str) {
        AbstractC0814h abstractC0814hB = AbstractC0814h.b(context);
        com.google.android.gms.common.e eVarF = com.google.android.gms.common.e.f();
        C0819m.l(aVar);
        C0819m.l(interfaceC0054b);
        this(context, looper, abstractC0814hB, eVarF, i, aVar, interfaceC0054b, str);
    }

    static /* bridge */ /* synthetic */ void c0(AbstractC0808b abstractC0808b, X x) {
        abstractC0808b.B = x;
        if (abstractC0808b.S()) {
            C0811e c0811e = x.d;
            C0820n.b().c(c0811e == null ? null : c0811e.b0());
        }
    }

    static /* bridge */ /* synthetic */ void d0(AbstractC0808b abstractC0808b, int i) {
        int i2;
        int i3;
        synchronized (abstractC0808b.m) {
            i2 = abstractC0808b.t;
        }
        if (i2 == 3) {
            abstractC0808b.A = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = abstractC0808b.l;
        handler.sendMessage(handler.obtainMessage(i3, abstractC0808b.C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean g0(AbstractC0808b abstractC0808b, int i, int i2, IInterface iInterface) {
        synchronized (abstractC0808b.m) {
            try {
                if (abstractC0808b.t != i) {
                    return false;
                }
                abstractC0808b.i0(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean h0(AbstractC0808b abstractC0808b) {
        if (abstractC0808b.A || TextUtils.isEmpty(abstractC0808b.E()) || TextUtils.isEmpty(abstractC0808b.B())) {
            return false;
        }
        try {
            Class.forName(abstractC0808b.E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(int i, IInterface iInterface) {
        i0 i0Var;
        C0819m.a((i == 4) == (iInterface != null));
        synchronized (this.m) {
            try {
                this.t = i;
                this.q = iInterface;
                if (i == 1) {
                    U u = this.s;
                    if (u != null) {
                        AbstractC0814h abstractC0814h = this.j;
                        String strB = this.g.b();
                        C0819m.l(strB);
                        abstractC0814h.e(strB, this.g.a(), 4225, u, X(), this.g.c());
                        this.s = null;
                    }
                } else if (i == 2 || i == 3) {
                    U u2 = this.s;
                    if (u2 != null && (i0Var = this.g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + i0Var.b() + " on " + i0Var.a());
                        AbstractC0814h abstractC0814h2 = this.j;
                        String strB2 = this.g.b();
                        C0819m.l(strB2);
                        abstractC0814h2.e(strB2, this.g.a(), 4225, u2, X(), this.g.c());
                        this.C.incrementAndGet();
                    }
                    U u3 = new U(this, this.C.get());
                    this.s = u3;
                    i0 i0Var2 = (this.t != 3 || B() == null) ? new i0(G(), F(), false, 4225, I()) : new i0(y().getPackageName(), B(), true, 4225, false);
                    this.g = i0Var2;
                    if (i0Var2.c() && n() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.g.b())));
                    }
                    AbstractC0814h abstractC0814h3 = this.j;
                    String strB3 = this.g.b();
                    C0819m.l(strB3);
                    if (!abstractC0814h3.f(new b0(strB3, this.g.a(), 4225, this.g.c()), u3, X(), w())) {
                        Log.w("GmsClient", "unable to connect to service: " + this.g.b() + " on " + this.g.a());
                        e0(16, null, this.C.get());
                    }
                } else if (i == 4) {
                    C0819m.l(iInterface);
                    K(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected Bundle A() {
        return new Bundle();
    }

    protected String B() {
        return null;
    }

    protected Set<Scope> C() {
        return Collections.EMPTY_SET;
    }

    public final T D() throws DeadObjectException {
        T t;
        synchronized (this.m) {
            try {
                if (this.t == 5) {
                    throw new DeadObjectException();
                }
                r();
                t = (T) this.q;
                C0819m.m(t, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    protected abstract String E();

    protected abstract String F();

    protected String G() {
        return "com.google.android.gms";
    }

    public C0811e H() {
        X x = this.B;
        if (x == null) {
            return null;
        }
        return x.d;
    }

    protected boolean I() {
        return n() >= 211700000;
    }

    public boolean J() {
        return this.B != null;
    }

    protected void K(T t) {
        this.c = System.currentTimeMillis();
    }

    protected void L(com.google.android.gms.common.b bVar) {
        this.d = bVar.h();
        this.e = System.currentTimeMillis();
    }

    protected void M(int i) {
        this.a = i;
        this.b = System.currentTimeMillis();
    }

    protected void N(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.l.sendMessage(this.l.obtainMessage(1, i2, -1, new V(this, i, iBinder, bundle)));
    }

    public boolean O() {
        return false;
    }

    public void P(String str) {
        this.y = str;
    }

    public void Q(int i) {
        this.l.sendMessage(this.l.obtainMessage(6, this.C.get(), i));
    }

    protected void R(c cVar, int i, PendingIntent pendingIntent) {
        C0819m.m(cVar, "Connection progress callbacks cannot be null.");
        this.p = cVar;
        this.l.sendMessage(this.l.obtainMessage(3, this.C.get(), i, pendingIntent));
    }

    public boolean S() {
        return false;
    }

    protected final String X() {
        String str = this.x;
        return str == null ? this.h.getClass().getName() : str;
    }

    public void a() {
        this.C.incrementAndGet();
        synchronized (this.r) {
            try {
                int size = this.r.size();
                for (int i = 0; i < size; i++) {
                    ((T) this.r.get(i)).d();
                }
                this.r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.n) {
            this.o = null;
        }
        i0(1, null);
    }

    public boolean b() {
        boolean z;
        synchronized (this.m) {
            z = this.t == 4;
        }
        return z;
    }

    public void c(String str) {
        this.f = str;
        a();
    }

    public boolean d() {
        boolean z;
        synchronized (this.m) {
            int i = this.t;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public String e() {
        i0 i0Var;
        if (!b() || (i0Var = this.g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return i0Var.a();
    }

    protected final void e0(int i, Bundle bundle, int i2) {
        this.l.sendMessage(this.l.obtainMessage(7, i2, -1, new W(this, i, null)));
    }

    public void f(c cVar) {
        C0819m.m(cVar, "Connection progress callbacks cannot be null.");
        this.p = cVar;
        i0(2, null);
    }

    public boolean g() {
        return true;
    }

    public boolean h() {
        return false;
    }

    public void k(IAccountAccessor iAccountAccessor, Set<Scope> set) {
        Bundle bundleA = A();
        String str = this.y;
        int i = com.google.android.gms.common.e.a;
        Scope[] scopeArr = C0812f.o;
        Bundle bundle = new Bundle();
        int i2 = this.w;
        com.google.android.gms.common.d[] dVarArr = C0812f.p;
        C0812f c0812f = new C0812f(6, i2, i, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        c0812f.d = this.h.getPackageName();
        c0812f.g = bundleA;
        if (set != null) {
            c0812f.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (h()) {
            Account accountU = u();
            if (accountU == null) {
                accountU = new Account("<<default account>>", "com.google");
            }
            c0812f.h = accountU;
            if (iAccountAccessor != null) {
                c0812f.e = iAccountAccessor.asBinder();
            }
        } else if (O()) {
            c0812f.h = u();
        }
        c0812f.i = E;
        c0812f.j = v();
        if (S()) {
            c0812f.m = true;
        }
        try {
            try {
                synchronized (this.n) {
                    try {
                        IGmsServiceBroker iGmsServiceBroker = this.o;
                        if (iGmsServiceBroker != null) {
                            iGmsServiceBroker.W2(new zzd(this, this.C.get()), c0812f);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e2) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
                N(8, null, null, this.C.get());
            }
        } catch (DeadObjectException e3) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e3);
            Q(3);
        } catch (SecurityException e4) {
            throw e4;
        }
    }

    public void l(e eVar) {
        eVar.a();
    }

    public int n() {
        return com.google.android.gms.common.e.a;
    }

    public final com.google.android.gms.common.d[] o() {
        X x = this.B;
        if (x == null) {
            return null;
        }
        return x.b;
    }

    public String p() {
        return this.f;
    }

    public void q() {
        int iH = this.k.h(this.h, n());
        if (iH == 0) {
            f(new d());
        } else {
            i0(1, null);
            R(new d(), iH, null);
        }
    }

    protected final void r() {
        if (!b()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract T s(IBinder iBinder);

    protected boolean t() {
        return false;
    }

    public Account u() {
        return null;
    }

    public com.google.android.gms.common.d[] v() {
        return E;
    }

    protected Executor w() {
        return null;
    }

    public Bundle x() {
        return null;
    }

    public final Context y() {
        return this.h;
    }

    public int z() {
        return this.w;
    }

    protected AbstractC0808b(Context context, Looper looper, AbstractC0814h abstractC0814h, com.google.android.gms.common.e eVar, int i, a aVar, InterfaceC0054b interfaceC0054b, String str) {
        this.f = null;
        this.m = new Object();
        this.n = new Object();
        this.r = new ArrayList();
        this.t = 1;
        this.z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        C0819m.m(context, "Context must not be null");
        this.h = context;
        C0819m.m(looper, "Looper must not be null");
        this.i = looper;
        C0819m.m(abstractC0814h, "Supervisor must not be null");
        this.j = abstractC0814h;
        C0819m.m(eVar, "API availability must not be null");
        this.k = eVar;
        this.l = new S(this, looper);
        this.w = i;
        this.u = aVar;
        this.v = interfaceC0054b;
        this.x = str;
    }
}
