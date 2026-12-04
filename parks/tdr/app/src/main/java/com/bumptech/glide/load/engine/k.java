package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EngineJob.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class k<R> implements h.b<R>, S3.a.f {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final c f15804z = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f15805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S3.c f15806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o.a f15807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p062m0.e<k<?>> f15808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f15809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f15810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C3.a f15811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C3.a f15812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C3.a f15813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C3.a f15814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f15815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p116x3.e f15816l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f15818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f15819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f15820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p126z3.c<?> f15821q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    p116x3.a f15822r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15823s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    GlideException f15824t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f15825u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    o<?> f15826v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private h<R> f15827w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f15828x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f15829y;

    /* JADX INFO: compiled from: EngineJob.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N3.j f15830a;

        a(N3.j jVar) {
            this.f15830a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f15830a.f()) {
                synchronized (k.this) {
                    try {
                        if (k.this.f15805a.d(this.f15830a)) {
                            k.this.e(this.f15830a);
                        }
                        k.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N3.j f15832a;

        b(N3.j jVar) {
            this.f15832a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f15832a.f()) {
                synchronized (k.this) {
                    try {
                        if (k.this.f15805a.d(this.f15832a)) {
                            k.this.f15826v.a();
                            k.this.f(this.f15832a);
                            k.this.r(this.f15832a);
                        }
                        k.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static class c {
        c() {
        }

        public <R> o<R> a(p126z3.c<R> cVar, boolean z4, p116x3.e eVar, o.a aVar) {
            return new o<>(cVar, z4, true, eVar, aVar);
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final N3.j f15834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f15835b;

        d(N3.j jVar, Executor executor) {
            this.f15834a = jVar;
            this.f15835b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f15834a.equals(((d) obj).f15834a);
            }
            return false;
        }

        public int hashCode() {
            return this.f15834a.hashCode();
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f15836a;

        e() {
            this(new ArrayList(2));
        }

        private static d h(N3.j jVar) {
            return new d(jVar, R3.e.a());
        }

        void a(N3.j jVar, Executor executor) {
            this.f15836a.add(new d(jVar, executor));
        }

        void clear() {
            this.f15836a.clear();
        }

        boolean d(N3.j jVar) {
            return this.f15836a.contains(h(jVar));
        }

        e g() {
            return new e(new ArrayList(this.f15836a));
        }

        void i(N3.j jVar) {
            this.f15836a.remove(h(jVar));
        }

        boolean isEmpty() {
            return this.f15836a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f15836a.iterator();
        }

        int size() {
            return this.f15836a.size();
        }

        e(List<d> list) {
            this.f15836a = list;
        }
    }

    k(C3.a aVar, C3.a aVar2, C3.a aVar3, C3.a aVar4, l lVar, o.a aVar5, p062m0.e<k<?>> eVar) {
        this(aVar, aVar2, aVar3, aVar4, lVar, aVar5, eVar, f15804z);
    }

    private C3.a j() {
        if (this.f15818n) {
            return this.f15813i;
        }
        return this.f15819o ? this.f15814j : this.f15812h;
    }

    private boolean m() {
        return this.f15825u || this.f15823s || this.f15828x;
    }

    private synchronized void q() {
        if (this.f15816l == null) {
            throw new IllegalArgumentException();
        }
        this.f15805a.clear();
        this.f15816l = null;
        this.f15826v = null;
        this.f15821q = null;
        this.f15825u = false;
        this.f15828x = false;
        this.f15823s = false;
        this.f15829y = false;
        this.f15827w.D(false);
        this.f15827w = null;
        this.f15824t = null;
        this.f15822r = null;
        this.f15808d.a(this);
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void a(h<?> hVar) {
        j().execute(hVar);
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void b(GlideException glideException) {
        synchronized (this) {
            this.f15824t = glideException;
        }
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.h.b
    public void c(p126z3.c<R> cVar, p116x3.a aVar, boolean z4) {
        synchronized (this) {
            this.f15821q = cVar;
            this.f15822r = aVar;
            this.f15829y = z4;
        }
        o();
    }

    synchronized void d(N3.j jVar, Executor executor) {
        try {
            this.f15806b.c();
            this.f15805a.a(jVar, executor);
            if (this.f15823s) {
                k(1);
                executor.execute(new b(jVar));
            } else if (this.f15825u) {
                k(1);
                executor.execute(new a(jVar));
            } else {
                R3.k.a(!this.f15828x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    void e(N3.j jVar) {
        try {
            jVar.b(this.f15824t);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void f(N3.j jVar) {
        try {
            jVar.c(this.f15826v, this.f15822r, this.f15829y);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    @Override // S3.a.f
    public S3.c g() {
        return this.f15806b;
    }

    void h() {
        if (m()) {
            return;
        }
        this.f15828x = true;
        this.f15827w.j();
        this.f15810f.c(this, this.f15816l);
    }

    void i() {
        o<?> oVar;
        synchronized (this) {
            try {
                this.f15806b.c();
                R3.k.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.f15815k.decrementAndGet();
                R3.k.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    oVar = this.f15826v;
                    q();
                } else {
                    oVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (oVar != null) {
            oVar.g();
        }
    }

    synchronized void k(int i5) {
        o<?> oVar;
        R3.k.a(m(), "Not yet complete!");
        if (this.f15815k.getAndAdd(i5) == 0 && (oVar = this.f15826v) != null) {
            oVar.a();
        }
    }

    synchronized k<R> l(p116x3.e eVar, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f15816l = eVar;
        this.f15817m = z4;
        this.f15818n = z5;
        this.f15819o = z6;
        this.f15820p = z7;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f15806b.c();
                if (this.f15828x) {
                    q();
                    return;
                }
                if (this.f15805a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f15825u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f15825u = true;
                p116x3.e eVar = this.f15816l;
                e eVarG = this.f15805a.g();
                k(eVarG.size() + 1);
                this.f15810f.a(this, eVar, null);
                for (d dVar : eVarG) {
                    dVar.f15835b.execute(new a(dVar.f15834a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void o() {
        synchronized (this) {
            try {
                this.f15806b.c();
                if (this.f15828x) {
                    this.f15821q.b();
                    q();
                    return;
                }
                if (this.f15805a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f15823s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f15826v = this.f15809e.a(this.f15821q, this.f15817m, this.f15816l, this.f15807c);
                this.f15823s = true;
                e eVarG = this.f15805a.g();
                k(eVarG.size() + 1);
                this.f15810f.a(this, this.f15816l, this.f15826v);
                for (d dVar : eVarG) {
                    dVar.f15835b.execute(new b(dVar.f15834a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        return this.f15820p;
    }

    synchronized void r(N3.j jVar) {
        try {
            this.f15806b.c();
            this.f15805a.i(jVar);
            if (this.f15805a.isEmpty()) {
                h();
                if (this.f15823s || this.f15825u) {
                    if (this.f15815k.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(h<R> hVar) {
        try {
            this.f15827w = hVar;
            (hVar.N() ? this.f15811g : j()).execute(hVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    k(C3.a aVar, C3.a aVar2, C3.a aVar3, C3.a aVar4, l lVar, o.a aVar5, p062m0.e<k<?>> eVar, c cVar) {
        this.f15805a = new e();
        this.f15806b = S3.c.a();
        this.f15815k = new AtomicInteger();
        this.f15811g = aVar;
        this.f15812h = aVar2;
        this.f15813i = aVar3;
        this.f15814j = aVar4;
        this.f15810f = lVar;
        this.f15807c = aVar5;
        this.f15808d = eVar;
        this.f15809e = cVar;
    }
}
