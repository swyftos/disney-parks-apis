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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2597b<T extends IInterface> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f26635A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private volatile X f26636B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected AtomicInteger f26637C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f26639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f26640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f26642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f26643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    i0 f26644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f26645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Looper f26646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC2603h f26647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.common.e f26648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Handler f26649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f26650m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f26651n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private IGmsServiceBroker f26652o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected c f26653p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IInterface f26654q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f26655r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private U f26656s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f26657t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f26658u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC0288b f26659v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f26660w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f26661x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile String f26662y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.google.android.gms.common.b f26663z;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final com.google.android.gms.common.d[] f26634E = new com.google.android.gms.common.d[0];

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String[] f26633D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface a {
        void G(Bundle bundle);

        void S(int i10);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface InterfaceC0288b {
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

        @Override // com.google.android.gms.common.internal.AbstractC2597b.c
        public final void a(com.google.android.gms.common.b bVar) {
            if (bVar.a0()) {
                AbstractC2597b abstractC2597b = AbstractC2597b.this;
                abstractC2597b.k(null, abstractC2597b.C());
            } else if (AbstractC2597b.this.f26659v != null) {
                AbstractC2597b.this.f26659v.V(bVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$e */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected AbstractC2597b(Context context, Looper looper, int i10, a aVar, InterfaceC0288b interfaceC0288b, String str) {
        AbstractC2603h abstractC2603hB = AbstractC2603h.b(context);
        com.google.android.gms.common.e eVarF = com.google.android.gms.common.e.f();
        C2608m.l(aVar);
        C2608m.l(interfaceC0288b);
        this(context, looper, abstractC2603hB, eVarF, i10, aVar, interfaceC0288b, str);
    }

    static /* bridge */ /* synthetic */ void c0(AbstractC2597b abstractC2597b, X x10) {
        abstractC2597b.f26636B = x10;
        if (abstractC2597b.S()) {
            C2600e c2600e = x10.f26632d;
            C2609n.b().c(c2600e == null ? null : c2600e.b0());
        }
    }

    static /* bridge */ /* synthetic */ void d0(AbstractC2597b abstractC2597b, int i10) {
        int i11;
        int i12;
        synchronized (abstractC2597b.f26650m) {
            i11 = abstractC2597b.f26657t;
        }
        if (i11 == 3) {
            abstractC2597b.f26635A = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = abstractC2597b.f26649l;
        handler.sendMessage(handler.obtainMessage(i12, abstractC2597b.f26637C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean g0(AbstractC2597b abstractC2597b, int i10, int i11, IInterface iInterface) {
        synchronized (abstractC2597b.f26650m) {
            try {
                if (abstractC2597b.f26657t != i10) {
                    return false;
                }
                abstractC2597b.i0(i11, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean h0(AbstractC2597b abstractC2597b) {
        if (abstractC2597b.f26635A || TextUtils.isEmpty(abstractC2597b.E()) || TextUtils.isEmpty(abstractC2597b.B())) {
            return false;
        }
        try {
            Class.forName(abstractC2597b.E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(int i10, IInterface iInterface) {
        i0 i0Var;
        C2608m.a((i10 == 4) == (iInterface != null));
        synchronized (this.f26650m) {
            try {
                this.f26657t = i10;
                this.f26654q = iInterface;
                if (i10 == 1) {
                    U u10 = this.f26656s;
                    if (u10 != null) {
                        AbstractC2603h abstractC2603h = this.f26647j;
                        String strB = this.f26644g.b();
                        C2608m.l(strB);
                        abstractC2603h.e(strB, this.f26644g.a(), 4225, u10, X(), this.f26644g.c());
                        this.f26656s = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    U u11 = this.f26656s;
                    if (u11 != null && (i0Var = this.f26644g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + i0Var.b() + " on " + i0Var.a());
                        AbstractC2603h abstractC2603h2 = this.f26647j;
                        String strB2 = this.f26644g.b();
                        C2608m.l(strB2);
                        abstractC2603h2.e(strB2, this.f26644g.a(), 4225, u11, X(), this.f26644g.c());
                        this.f26637C.incrementAndGet();
                    }
                    U u12 = new U(this, this.f26637C.get());
                    this.f26656s = u12;
                    i0 i0Var2 = (this.f26657t != 3 || B() == null) ? new i0(G(), F(), false, 4225, I()) : new i0(y().getPackageName(), B(), true, 4225, false);
                    this.f26644g = i0Var2;
                    if (i0Var2.c() && n() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f26644g.b())));
                    }
                    AbstractC2603h abstractC2603h3 = this.f26647j;
                    String strB3 = this.f26644g.b();
                    C2608m.l(strB3);
                    if (!abstractC2603h3.f(new b0(strB3, this.f26644g.a(), 4225, this.f26644g.c()), u12, X(), w())) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f26644g.b() + " on " + this.f26644g.a());
                        e0(16, null, this.f26637C.get());
                    }
                } else if (i10 == 4) {
                    C2608m.l(iInterface);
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
        T t10;
        synchronized (this.f26650m) {
            try {
                if (this.f26657t == 5) {
                    throw new DeadObjectException();
                }
                r();
                t10 = (T) this.f26654q;
                C2608m.m(t10, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }

    protected abstract String E();

    protected abstract String F();

    protected String G() {
        return "com.google.android.gms";
    }

    public C2600e H() {
        X x10 = this.f26636B;
        if (x10 == null) {
            return null;
        }
        return x10.f26632d;
    }

    protected boolean I() {
        return n() >= 211700000;
    }

    public boolean J() {
        return this.f26636B != null;
    }

    protected void K(T t10) {
        this.f26640c = System.currentTimeMillis();
    }

    protected void L(com.google.android.gms.common.b bVar) {
        this.f26641d = bVar.h();
        this.f26642e = System.currentTimeMillis();
    }

    protected void M(int i10) {
        this.f26638a = i10;
        this.f26639b = System.currentTimeMillis();
    }

    protected void N(int i10, IBinder iBinder, Bundle bundle, int i11) {
        this.f26649l.sendMessage(this.f26649l.obtainMessage(1, i11, -1, new V(this, i10, iBinder, bundle)));
    }

    public boolean O() {
        return false;
    }

    public void P(String str) {
        this.f26662y = str;
    }

    public void Q(int i10) {
        this.f26649l.sendMessage(this.f26649l.obtainMessage(6, this.f26637C.get(), i10));
    }

    protected void R(c cVar, int i10, PendingIntent pendingIntent) {
        C2608m.m(cVar, "Connection progress callbacks cannot be null.");
        this.f26653p = cVar;
        this.f26649l.sendMessage(this.f26649l.obtainMessage(3, this.f26637C.get(), i10, pendingIntent));
    }

    public boolean S() {
        return false;
    }

    protected final String X() {
        String str = this.f26661x;
        return str == null ? this.f26645h.getClass().getName() : str;
    }

    public void a() {
        this.f26637C.incrementAndGet();
        synchronized (this.f26655r) {
            try {
                int size = this.f26655r.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((T) this.f26655r.get(i10)).d();
                }
                this.f26655r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f26651n) {
            this.f26652o = null;
        }
        i0(1, null);
    }

    public boolean b() {
        boolean z10;
        synchronized (this.f26650m) {
            z10 = this.f26657t == 4;
        }
        return z10;
    }

    public void c(String str) {
        this.f26643f = str;
        a();
    }

    public boolean d() {
        boolean z10;
        synchronized (this.f26650m) {
            int i10 = this.f26657t;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public String e() {
        i0 i0Var;
        if (!b() || (i0Var = this.f26644g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return i0Var.a();
    }

    protected final void e0(int i10, Bundle bundle, int i11) {
        this.f26649l.sendMessage(this.f26649l.obtainMessage(7, i11, -1, new W(this, i10, null)));
    }

    public void f(c cVar) {
        C2608m.m(cVar, "Connection progress callbacks cannot be null.");
        this.f26653p = cVar;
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
        String str = this.f26662y;
        int i10 = com.google.android.gms.common.e.f26580a;
        Scope[] scopeArr = C2601f.f26701o;
        Bundle bundle = new Bundle();
        int i11 = this.f26660w;
        com.google.android.gms.common.d[] dVarArr = C2601f.f26702p;
        C2601f c2601f = new C2601f(6, i11, i10, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        c2601f.f26706d = this.f26645h.getPackageName();
        c2601f.f26709g = bundleA;
        if (set != null) {
            c2601f.f26708f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (h()) {
            Account accountU = u();
            if (accountU == null) {
                accountU = new Account("<<default account>>", "com.google");
            }
            c2601f.f26710h = accountU;
            if (iAccountAccessor != null) {
                c2601f.f26707e = iAccountAccessor.asBinder();
            }
        } else if (O()) {
            c2601f.f26710h = u();
        }
        c2601f.f26711i = f26634E;
        c2601f.f26712j = v();
        if (S()) {
            c2601f.f26715m = true;
        }
        try {
            try {
                synchronized (this.f26651n) {
                    try {
                        IGmsServiceBroker iGmsServiceBroker = this.f26652o;
                        if (iGmsServiceBroker != null) {
                            iGmsServiceBroker.X2(new zzd(this, this.f26637C.get()), c2601f);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e10) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
                N(8, null, null, this.f26637C.get());
            }
        } catch (DeadObjectException e11) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e11);
            Q(3);
        } catch (SecurityException e12) {
            throw e12;
        }
    }

    public void l(e eVar) {
        eVar.a();
    }

    public int n() {
        return com.google.android.gms.common.e.f26580a;
    }

    public final com.google.android.gms.common.d[] o() {
        X x10 = this.f26636B;
        if (x10 == null) {
            return null;
        }
        return x10.f26630b;
    }

    public String p() {
        return this.f26643f;
    }

    public void q() {
        int iH = this.f26648k.h(this.f26645h, n());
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
        return f26634E;
    }

    protected Executor w() {
        return null;
    }

    public Bundle x() {
        return null;
    }

    public final Context y() {
        return this.f26645h;
    }

    public int z() {
        return this.f26660w;
    }

    protected AbstractC2597b(Context context, Looper looper, AbstractC2603h abstractC2603h, com.google.android.gms.common.e eVar, int i10, a aVar, InterfaceC0288b interfaceC0288b, String str) {
        this.f26643f = null;
        this.f26650m = new Object();
        this.f26651n = new Object();
        this.f26655r = new ArrayList();
        this.f26657t = 1;
        this.f26663z = null;
        this.f26635A = false;
        this.f26636B = null;
        this.f26637C = new AtomicInteger(0);
        C2608m.m(context, "Context must not be null");
        this.f26645h = context;
        C2608m.m(looper, "Looper must not be null");
        this.f26646i = looper;
        C2608m.m(abstractC2603h, "Supervisor must not be null");
        this.f26647j = abstractC2603h;
        C2608m.m(eVar, "API availability must not be null");
        this.f26648k = eVar;
        this.f26649l = new S(this, looper);
        this.f26660w = i10;
        this.f26658u = aVar;
        this.f26659v = interfaceC0288b;
        this.f26661x = str;
    }
}
