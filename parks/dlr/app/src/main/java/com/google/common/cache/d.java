package com.google.common.cache;

import com.google.common.base.a0;
import com.google.common.base.d0;
import com.google.common.base.z;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class d<K, V> {
    static final z<? extends com.google.common.cache.b> q = a0.c(new a());
    static final h r = new h(0, 0, 0, 0, 0, 0);
    static final z<com.google.common.cache.b> s = new b();
    static final d0 t = new c();
    u<? super K, ? super V> f;
    k.t g;
    k.t h;
    com.google.common.base.i<Object> l;
    com.google.common.base.i<Object> m;
    s<? super K, ? super V> n;
    d0 o;
    boolean a = true;
    int b = -1;
    int c = -1;
    long d = -1;
    long e = -1;
    long i = -1;
    long j = -1;
    long k = -1;
    z<? extends com.google.common.cache.b> p = q;

    class a implements com.google.common.cache.b {
        a() {
        }

        @Override // com.google.common.cache.b
        public void a(int i) {
        }

        @Override // com.google.common.cache.b
        public void b() {
        }

        @Override // com.google.common.cache.b
        public void c(long j) {
        }

        @Override // com.google.common.cache.b
        public void d(int i) {
        }

        @Override // com.google.common.cache.b
        public void e(long j) {
        }

        @Override // com.google.common.cache.b
        public h f() {
            return d.r;
        }
    }

    class b implements z<com.google.common.cache.b> {
        b() {
        }

        @Override // com.google.common.base.z
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.b get() {
            return new com.google.common.cache.a();
        }
    }

    class c extends d0 {
        c() {
        }

        @Override // com.google.common.base.d0
        public long a() {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.d$d, reason: collision with other inner class name */
    private static final class C0005d {
        static final Logger a = Logger.getLogger(d.class.getName());
    }

    enum e implements s<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.s
        public void onRemoval(t<Object, Object> tVar) {
        }
    }

    enum f implements u<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.u
        public int weigh(Object obj, Object obj2) {
            return 1;
        }
    }

    private d() {
    }

    public static d<Object, Object> C() {
        return new d<>();
    }

    private void c() {
        com.google.common.base.s.z(this.k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    private void d() {
        if (this.f == null) {
            com.google.common.base.s.z(this.e == -1, "maximumWeight requires weigher");
        } else if (this.a) {
            com.google.common.base.s.z(this.e != -1, "weigher requires maximumWeight");
        } else if (this.e == -1) {
            C0005d.a.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public static d<Object, Object> h(com.google.common.cache.e eVar) {
        return eVar.e().z();
    }

    public static d<Object, Object> i(String str) {
        return h(com.google.common.cache.e.d(str));
    }

    public d<K, V> A(long j) {
        long j2 = this.d;
        com.google.common.base.s.C(j2 == -1, "maximum size was already set to %s", j2);
        long j3 = this.e;
        com.google.common.base.s.C(j3 == -1, "maximum weight was already set to %s", j3);
        com.google.common.base.s.z(this.f == null, "maximum size can not be combined with weigher");
        com.google.common.base.s.e(j >= 0, "maximum size must not be negative");
        this.d = j;
        return this;
    }

    public d<K, V> B(long j) {
        long j2 = this.e;
        com.google.common.base.s.C(j2 == -1, "maximum weight was already set to %s", j2);
        long j3 = this.d;
        com.google.common.base.s.C(j3 == -1, "maximum size was already set to %s", j3);
        com.google.common.base.s.e(j >= 0, "maximum weight must not be negative");
        this.e = j;
        return this;
    }

    public d<K, V> D() {
        this.p = s;
        return this;
    }

    public d<K, V> E(long j, TimeUnit timeUnit) {
        com.google.common.base.s.s(timeUnit);
        long j2 = this.k;
        com.google.common.base.s.C(j2 == -1, "refresh was already set to %s ns", j2);
        com.google.common.base.s.k(j > 0, "duration must be positive: %s %s", j, timeUnit);
        this.k = timeUnit.toNanos(j);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> d<K1, V1> F(s<? super K1, ? super V1> sVar) {
        com.google.common.base.s.y(this.n == null);
        this.n = (s) com.google.common.base.s.s(sVar);
        return this;
    }

    d<K, V> G(k.t tVar) {
        k.t tVar2 = this.g;
        com.google.common.base.s.D(tVar2 == null, "Key strength was already set to %s", tVar2);
        this.g = (k.t) com.google.common.base.s.s(tVar);
        return this;
    }

    d<K, V> H(k.t tVar) {
        k.t tVar2 = this.h;
        com.google.common.base.s.D(tVar2 == null, "Value strength was already set to %s", tVar2);
        this.h = (k.t) com.google.common.base.s.s(tVar);
        return this;
    }

    public d<K, V> I() {
        return H(k.t.SOFT);
    }

    public d<K, V> J(d0 d0Var) {
        com.google.common.base.s.y(this.o == null);
        this.o = (d0) com.google.common.base.s.s(d0Var);
        return this;
    }

    d<K, V> K(com.google.common.base.i<Object> iVar) {
        com.google.common.base.i<Object> iVar2 = this.m;
        com.google.common.base.s.D(iVar2 == null, "value equivalence was already set to %s", iVar2);
        this.m = (com.google.common.base.i) com.google.common.base.s.s(iVar);
        return this;
    }

    public d<K, V> L() {
        return G(k.t.WEAK);
    }

    public d<K, V> M() {
        return H(k.t.WEAK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> d<K1, V1> N(u<? super K1, ? super V1> uVar) {
        com.google.common.base.s.y(this.f == null);
        if (this.a) {
            long j = this.d;
            com.google.common.base.s.C(j == -1, "weigher can not be combined with maximum size (%s provided)", j);
        }
        this.f = (u) com.google.common.base.s.s(uVar);
        return this;
    }

    public <K1 extends K, V1 extends V> com.google.common.cache.c<K1, V1> a() {
        d();
        c();
        return new k.o(this);
    }

    public <K1 extends K, V1 extends V> j<K1, V1> b(g<? super K1, V1> gVar) {
        d();
        return new k.n(this, gVar);
    }

    public d<K, V> e(int i) {
        int i2 = this.c;
        com.google.common.base.s.B(i2 == -1, "concurrency level was already set to %s", i2);
        com.google.common.base.s.d(i > 0);
        this.c = i;
        return this;
    }

    public d<K, V> f(long j, TimeUnit timeUnit) {
        long j2 = this.j;
        com.google.common.base.s.C(j2 == -1, "expireAfterAccess was already set to %s ns", j2);
        com.google.common.base.s.k(j >= 0, "duration cannot be negative: %s %s", j, timeUnit);
        this.j = timeUnit.toNanos(j);
        return this;
    }

    public d<K, V> g(long j, TimeUnit timeUnit) {
        long j2 = this.i;
        com.google.common.base.s.C(j2 == -1, "expireAfterWrite was already set to %s ns", j2);
        com.google.common.base.s.k(j >= 0, "duration cannot be negative: %s %s", j, timeUnit);
        this.i = timeUnit.toNanos(j);
        return this;
    }

    int j() {
        int i = this.c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    long k() {
        long j = this.j;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    long l() {
        long j = this.i;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    int m() {
        int i = this.b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    com.google.common.base.i<Object> n() {
        return (com.google.common.base.i) com.google.common.base.m.a(this.l, o().defaultEquivalence());
    }

    k.t o() {
        return (k.t) com.google.common.base.m.a(this.g, k.t.STRONG);
    }

    long p() {
        if (this.i == 0 || this.j == 0) {
            return 0L;
        }
        return this.f == null ? this.d : this.e;
    }

    long q() {
        long j = this.k;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    <K1 extends K, V1 extends V> s<K1, V1> r() {
        return (s) com.google.common.base.m.a(this.n, e.INSTANCE);
    }

    z<? extends com.google.common.cache.b> s() {
        return this.p;
    }

    d0 t(boolean z) {
        d0 d0Var = this.o;
        if (d0Var != null) {
            return d0Var;
        }
        return z ? d0.b() : t;
    }

    public String toString() {
        com.google.common.base.m.b bVarC = com.google.common.base.m.c(this);
        int i = this.b;
        if (i != -1) {
            bVarC.b("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            bVarC.b("concurrencyLevel", i2);
        }
        long j = this.d;
        if (j != -1) {
            bVarC.c("maximumSize", j);
        }
        long j2 = this.e;
        if (j2 != -1) {
            bVarC.c("maximumWeight", j2);
        }
        if (this.i != -1) {
            bVarC.d("expireAfterWrite", this.i + "ns");
        }
        if (this.j != -1) {
            bVarC.d("expireAfterAccess", this.j + "ns");
        }
        k.t tVar = this.g;
        if (tVar != null) {
            bVarC.d("keyStrength", com.google.common.base.c.f(tVar.toString()));
        }
        k.t tVar2 = this.h;
        if (tVar2 != null) {
            bVarC.d("valueStrength", com.google.common.base.c.f(tVar2.toString()));
        }
        if (this.l != null) {
            bVarC.k("keyEquivalence");
        }
        if (this.m != null) {
            bVarC.k("valueEquivalence");
        }
        if (this.n != null) {
            bVarC.k("removalListener");
        }
        return bVarC.toString();
    }

    com.google.common.base.i<Object> u() {
        return (com.google.common.base.i) com.google.common.base.m.a(this.m, v().defaultEquivalence());
    }

    k.t v() {
        return (k.t) com.google.common.base.m.a(this.h, k.t.STRONG);
    }

    <K1 extends K, V1 extends V> u<K1, V1> w() {
        return (u) com.google.common.base.m.a(this.f, f.INSTANCE);
    }

    public d<K, V> x(int i) {
        int i2 = this.b;
        com.google.common.base.s.B(i2 == -1, "initial capacity was already set to %s", i2);
        com.google.common.base.s.d(i >= 0);
        this.b = i;
        return this;
    }

    d<K, V> y(com.google.common.base.i<Object> iVar) {
        com.google.common.base.i<Object> iVar2 = this.l;
        com.google.common.base.s.D(iVar2 == null, "key equivalence was already set to %s", iVar2);
        this.l = (com.google.common.base.i) com.google.common.base.s.s(iVar);
        return this;
    }

    d<K, V> z() {
        this.a = false;
        return this;
    }
}
