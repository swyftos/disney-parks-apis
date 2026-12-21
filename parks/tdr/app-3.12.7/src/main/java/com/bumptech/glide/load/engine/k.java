package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EngineJob.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class k<R> implements h.b<R>, R3.a.f {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final c f25282z = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f25283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final R3.c f25284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o.a f25285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p146l0.e<k<?>> f25286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f25287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f25288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final B3.a f25289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B3.a f25290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final B3.a f25291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final B3.a f25292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f25293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p291w3.e f25294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f25295m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f25296n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f25297o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f25298p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p317y3.c<?> f25299q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    p291w3.a f25300r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f25301s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    GlideException f25302t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f25303u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    o<?> f25304v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private h<R> f25305w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f25306x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f25307y;

    /* JADX INFO: compiled from: EngineJob.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final M3.j f25308a;

        a(M3.j jVar) {
            this.f25308a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f25308a.g()) {
                synchronized (k.this) {
                    try {
                        if (k.this.f25283a.d(this.f25308a)) {
                            k.this.e(this.f25308a);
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
        private final M3.j f25310a;

        b(M3.j jVar) {
            this.f25310a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f25310a.g()) {
                synchronized (k.this) {
                    try {
                        if (k.this.f25283a.d(this.f25310a)) {
                            k.this.f25304v.a();
                            k.this.f(this.f25310a);
                            k.this.r(this.f25310a);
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

        public <R> o<R> a(p317y3.c<R> cVar, boolean z10, p291w3.e eVar, o.a aVar) {
            return new o<>(cVar, z10, true, eVar, aVar);
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final M3.j f25312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f25313b;

        d(M3.j jVar, Executor executor) {
            this.f25312a = jVar;
            this.f25313b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f25312a.equals(((d) obj).f25312a);
            }
            return false;
        }

        public int hashCode() {
            return this.f25312a.hashCode();
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f25314a;

        e() {
            this(new ArrayList(2));
        }

        private static d h(M3.j jVar) {
            return new d(jVar, Q3.e.a());
        }

        void a(M3.j jVar, Executor executor) {
            this.f25314a.add(new d(jVar, executor));
        }

        void clear() {
            this.f25314a.clear();
        }

        boolean d(M3.j jVar) {
            return this.f25314a.contains(h(jVar));
        }

        e g() {
            return new e(new ArrayList(this.f25314a));
        }

        void i(M3.j jVar) {
            this.f25314a.remove(h(jVar));
        }

        boolean isEmpty() {
            return this.f25314a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f25314a.iterator();
        }

        int size() {
            return this.f25314a.size();
        }

        e(List<d> list) {
            this.f25314a = list;
        }
    }

    k(B3.a aVar, B3.a aVar2, B3.a aVar3, B3.a aVar4, l lVar, o.a aVar5, p146l0.e<k<?>> eVar) {
        this(aVar, aVar2, aVar3, aVar4, lVar, aVar5, eVar, f25282z);
    }

    private B3.a j() {
        if (this.f25296n) {
            return this.f25291i;
        }
        return this.f25297o ? this.f25292j : this.f25290h;
    }

    private boolean m() {
        return this.f25303u || this.f25301s || this.f25306x;
    }

    private synchronized void q() {
        if (this.f25294l == null) {
            throw new IllegalArgumentException();
        }
        this.f25283a.clear();
        this.f25294l = null;
        this.f25304v = null;
        this.f25299q = null;
        this.f25303u = false;
        this.f25306x = false;
        this.f25301s = false;
        this.f25307y = false;
        this.f25305w.D(false);
        this.f25305w = null;
        this.f25302t = null;
        this.f25300r = null;
        this.f25286d.a(this);
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void a(h<?> hVar) {
        j().execute(hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.h.b
    public void b(p317y3.c<R> cVar, p291w3.a aVar, boolean z10) {
        synchronized (this) {
            this.f25299q = cVar;
            this.f25300r = aVar;
            this.f25307y = z10;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void c(GlideException glideException) {
        synchronized (this) {
            this.f25302t = glideException;
        }
        n();
    }

    synchronized void d(M3.j jVar, Executor executor) {
        try {
            this.f25284b.c();
            this.f25283a.a(jVar, executor);
            if (this.f25301s) {
                k(1);
                executor.execute(new b(jVar));
            } else if (this.f25303u) {
                k(1);
                executor.execute(new a(jVar));
            } else {
                Q3.k.a(!this.f25306x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    void e(M3.j jVar) {
        try {
            jVar.c(this.f25302t);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void f(M3.j jVar) {
        try {
            jVar.b(this.f25304v, this.f25300r, this.f25307y);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    @Override // R3.a.f
    public R3.c g() {
        return this.f25284b;
    }

    void h() {
        if (m()) {
            return;
        }
        this.f25306x = true;
        this.f25305w.j();
        this.f25288f.d(this, this.f25294l);
    }

    void i() {
        o<?> oVar;
        synchronized (this) {
            try {
                this.f25284b.c();
                Q3.k.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.f25293k.decrementAndGet();
                Q3.k.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    oVar = this.f25304v;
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

    synchronized void k(int i10) {
        o<?> oVar;
        Q3.k.a(m(), "Not yet complete!");
        if (this.f25293k.getAndAdd(i10) == 0 && (oVar = this.f25304v) != null) {
            oVar.a();
        }
    }

    synchronized k<R> l(p291w3.e eVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f25294l = eVar;
        this.f25295m = z10;
        this.f25296n = z11;
        this.f25297o = z12;
        this.f25298p = z13;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f25284b.c();
                if (this.f25306x) {
                    q();
                    return;
                }
                if (this.f25283a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f25303u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f25303u = true;
                p291w3.e eVar = this.f25294l;
                e eVarG = this.f25283a.g();
                k(eVarG.size() + 1);
                this.f25288f.c(this, eVar, null);
                for (d dVar : eVarG) {
                    dVar.f25313b.execute(new a(dVar.f25312a));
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
                this.f25284b.c();
                if (this.f25306x) {
                    this.f25299q.b();
                    q();
                    return;
                }
                if (this.f25283a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f25301s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f25304v = this.f25287e.a(this.f25299q, this.f25295m, this.f25294l, this.f25285c);
                this.f25301s = true;
                e eVarG = this.f25283a.g();
                k(eVarG.size() + 1);
                this.f25288f.c(this, this.f25294l, this.f25304v);
                for (d dVar : eVarG) {
                    dVar.f25313b.execute(new b(dVar.f25312a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        return this.f25298p;
    }

    synchronized void r(M3.j jVar) {
        try {
            this.f25284b.c();
            this.f25283a.i(jVar);
            if (this.f25283a.isEmpty()) {
                h();
                if (this.f25301s || this.f25303u) {
                    if (this.f25293k.get() == 0) {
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
            this.f25305w = hVar;
            (hVar.M() ? this.f25289g : j()).execute(hVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    k(B3.a aVar, B3.a aVar2, B3.a aVar3, B3.a aVar4, l lVar, o.a aVar5, p146l0.e<k<?>> eVar, c cVar) {
        this.f25283a = new e();
        this.f25284b = R3.c.a();
        this.f25293k = new AtomicInteger();
        this.f25289g = aVar;
        this.f25290h = aVar2;
        this.f25291i = aVar3;
        this.f25292j = aVar4;
        this.f25288f = lVar;
        this.f25285c = aVar5;
        this.f25286d = eVar;
        this.f25287e = cVar;
    }
}
