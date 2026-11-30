package wg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class l<R> implements h.b<R>, qh.a.f {
    private static final c z = new c();
    final e a;
    private final qh.c b;
    private final p.a c;
    private final t4.g<l<?>> d;
    private final c e;
    private final m f;
    private final zg.a g;
    private final zg.a h;
    private final zg.a i;
    private final zg.a j;
    private final AtomicInteger k;
    private ug.f l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private v<?> q;
    ug.a r;
    private boolean s;
    q t;
    private boolean u;
    p<?> v;
    private h<R> w;
    private volatile boolean x;
    private boolean y;

    private class a implements Runnable {
        private final com.bumptech.glide.request.h a;

        a(com.bumptech.glide.request.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.getLock()) {
                synchronized (l.this) {
                    try {
                        if (l.this.a.c(this.a)) {
                            l.this.f(this.a);
                        }
                        l.this.i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    private class b implements Runnable {
        private final com.bumptech.glide.request.h a;

        b(com.bumptech.glide.request.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.getLock()) {
                synchronized (l.this) {
                    try {
                        if (l.this.a.c(this.a)) {
                            l.this.v.c();
                            l.this.g(this.a);
                            l.this.r(this.a);
                        }
                        l.this.i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    static class c {
        c() {
        }

        public <R> p<R> a(v<R> vVar, boolean z, ug.f fVar, p.a aVar) {
            return new p<>(vVar, z, true, fVar, aVar);
        }
    }

    static final class d {
        final com.bumptech.glide.request.h a;
        final Executor b;

        d(com.bumptech.glide.request.h hVar, Executor executor) {
            this.a = hVar;
            this.b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    static final class e implements Iterable<d> {
        private final List<d> a;

        e() {
            this(new ArrayList(2));
        }

        private static d e(com.bumptech.glide.request.h hVar) {
            return new d(hVar, ph.e.a());
        }

        void a(com.bumptech.glide.request.h hVar, Executor executor) {
            this.a.add(new d(hVar, executor));
        }

        boolean c(com.bumptech.glide.request.h hVar) {
            return this.a.contains(e(hVar));
        }

        void clear() {
            this.a.clear();
        }

        e d() {
            return new e(new ArrayList(this.a));
        }

        void f(com.bumptech.glide.request.h hVar) {
            this.a.remove(e(hVar));
        }

        boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.a.iterator();
        }

        int size() {
            return this.a.size();
        }

        e(List<d> list) {
            this.a = list;
        }
    }

    l(zg.a aVar, zg.a aVar2, zg.a aVar3, zg.a aVar4, m mVar, p.a aVar5, t4.g<l<?>> gVar) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, gVar, z);
    }

    private zg.a j() {
        if (this.n) {
            return this.i;
        }
        return this.o ? this.j : this.h;
    }

    private boolean m() {
        return this.u || this.s || this.x;
    }

    private synchronized void q() {
        if (this.l == null) {
            throw new IllegalArgumentException();
        }
        this.a.clear();
        this.l = null;
        this.v = null;
        this.q = null;
        this.u = false;
        this.x = false;
        this.s = false;
        this.y = false;
        this.w.z(false);
        this.w = null;
        this.t = null;
        this.r = null;
        this.d.b(this);
    }

    @Override // wg.h.b
    public void a(h<?> hVar) {
        j().execute(hVar);
    }

    synchronized void b(com.bumptech.glide.request.h hVar, Executor executor) {
        try {
            this.b.c();
            this.a.a(hVar, executor);
            if (this.s) {
                k(1);
                executor.execute(new b(hVar));
            } else if (this.u) {
                k(1);
                executor.execute(new a(hVar));
            } else {
                ph.k.b(!this.x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wg.h.b
    public void c(v<R> vVar, ug.a aVar, boolean z2) {
        synchronized (this) {
            this.q = vVar;
            this.r = aVar;
            this.y = z2;
        }
        o();
    }

    @Override // wg.h.b
    public void d(q qVar) {
        synchronized (this) {
            this.t = qVar;
        }
        n();
    }

    @Override // qh.a.f
    public qh.c e() {
        return this.b;
    }

    void f(com.bumptech.glide.request.h hVar) {
        try {
            hVar.d(this.t);
        } catch (Throwable th2) {
            throw new wg.b(th2);
        }
    }

    void g(com.bumptech.glide.request.h hVar) {
        try {
            hVar.c(this.v, this.r, this.y);
        } catch (Throwable th2) {
            throw new wg.b(th2);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.x = true;
        this.w.f();
        this.f.c(this, this.l);
    }

    void i() {
        p<?> pVar;
        synchronized (this) {
            try {
                this.b.c();
                ph.k.b(m(), "Not yet complete!");
                int iDecrementAndGet = this.k.decrementAndGet();
                ph.k.b(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    pVar = this.v;
                    q();
                } else {
                    pVar = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (pVar != null) {
            pVar.f();
        }
    }

    synchronized void k(int i) {
        p<?> pVar;
        ph.k.b(m(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (pVar = this.v) != null) {
            pVar.c();
        }
    }

    synchronized l<R> l(ug.f fVar, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.l = fVar;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.b.c();
                if (this.x) {
                    q();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.u = true;
                ug.f fVar = this.l;
                e eVarD = this.a.d();
                k(eVarD.size() + 1);
                this.f.d(this, fVar, null);
                for (d dVar : eVarD) {
                    dVar.b.execute(new a(dVar.a));
                }
                i();
            } catch (Throwable th2) {
                throw th2;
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
                this.b.c();
                if (this.x) {
                    this.q.a();
                    q();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.v = this.e.a(this.q, this.m, this.l, this.c);
                this.s = true;
                e eVarD = this.a.d();
                k(eVarD.size() + 1);
                this.f.d(this, this.l, this.v);
                for (d dVar : eVarD) {
                    dVar.b.execute(new b(dVar.a));
                }
                i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    boolean p() {
        return this.p;
    }

    synchronized void r(com.bumptech.glide.request.h hVar) {
        try {
            this.b.c();
            this.a.f(hVar);
            if (this.a.isEmpty()) {
                h();
                if (this.s || this.u) {
                    if (this.k.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void s(h<R> hVar) {
        try {
            this.w = hVar;
            (hVar.G() ? this.g : j()).execute(hVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    l(zg.a aVar, zg.a aVar2, zg.a aVar3, zg.a aVar4, m mVar, p.a aVar5, t4.g<l<?>> gVar, c cVar) {
        this.a = new e();
        this.b = qh.c.a();
        this.k = new AtomicInteger();
        this.g = aVar;
        this.h = aVar2;
        this.i = aVar3;
        this.j = aVar4;
        this.f = mVar;
        this.c = aVar5;
        this.d = gVar;
        this.e = cVar;
    }
}
