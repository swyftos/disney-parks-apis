package zg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class l<R> implements h.b<R>, th.a.f {
    private static final c z = new c();
    final e a;
    private final th.c b;
    private final p.a c;
    private final x4.g<l<?>> d;
    private final c e;
    private final m f;
    private final ch.a g;
    private final ch.a h;
    private final ch.a i;
    private final ch.a j;
    private final AtomicInteger k;
    private xg.f l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private v<?> q;
    xg.a r;
    private boolean s;
    q t;
    private boolean u;
    p<?> v;
    private h<R> w;
    private volatile boolean x;
    private boolean y;

    private class a implements Runnable {
        private final com.bumptech.glide.request.j a;

        a(com.bumptech.glide.request.j jVar) {
            this.a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.getLock()) {
                synchronized (l.this) {
                    try {
                        if (l.this.a.d(this.a)) {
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
        private final com.bumptech.glide.request.j a;

        b(com.bumptech.glide.request.j jVar) {
            this.a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.getLock()) {
                synchronized (l.this) {
                    try {
                        if (l.this.a.d(this.a)) {
                            l.this.v.b();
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

        public <R> p<R> a(v<R> vVar, boolean z, xg.f fVar, p.a aVar) {
            return new p<>(vVar, z, true, fVar, aVar);
        }
    }

    static final class d {
        final com.bumptech.glide.request.j a;
        final Executor b;

        d(com.bumptech.glide.request.j jVar, Executor executor) {
            this.a = jVar;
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

        private static d f(com.bumptech.glide.request.j jVar) {
            return new d(jVar, sh.e.a());
        }

        void a(com.bumptech.glide.request.j jVar, Executor executor) {
            this.a.add(new d(jVar, executor));
        }

        void clear() {
            this.a.clear();
        }

        boolean d(com.bumptech.glide.request.j jVar) {
            return this.a.contains(f(jVar));
        }

        e e() {
            return new e(new ArrayList(this.a));
        }

        void g(com.bumptech.glide.request.j jVar) {
            this.a.remove(f(jVar));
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

    l(ch.a aVar, ch.a aVar2, ch.a aVar3, ch.a aVar4, m mVar, p.a aVar5, x4.g<l<?>> gVar) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, gVar, z);
    }

    private ch.a j() {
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
        this.d.a(this);
    }

    @Override // zg.h.b
    public void a(h<?> hVar) {
        j().execute(hVar);
    }

    synchronized void b(com.bumptech.glide.request.j jVar, Executor executor) {
        try {
            this.b.c();
            this.a.a(jVar, executor);
            if (this.s) {
                k(1);
                executor.execute(new b(jVar));
            } else if (this.u) {
                k(1);
                executor.execute(new a(jVar));
            } else {
                sh.k.a(!this.x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zg.h.b
    public void c(v<R> vVar, xg.a aVar, boolean z2) {
        synchronized (this) {
            this.q = vVar;
            this.r = aVar;
            this.y = z2;
        }
        o();
    }

    @Override // zg.h.b
    public void d(q qVar) {
        synchronized (this) {
            this.t = qVar;
        }
        n();
    }

    @Override // th.a.f
    public th.c e() {
        return this.b;
    }

    void f(com.bumptech.glide.request.j jVar) {
        try {
            jVar.d(this.t);
        } catch (Throwable th2) {
            throw new zg.b(th2);
        }
    }

    void g(com.bumptech.glide.request.j jVar) {
        try {
            jVar.c(this.v, this.r, this.y);
        } catch (Throwable th2) {
            throw new zg.b(th2);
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
                sh.k.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.k.decrementAndGet();
                sh.k.a(iDecrementAndGet >= 0, "Can't decrement below 0");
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
        sh.k.a(m(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (pVar = this.v) != null) {
            pVar.b();
        }
    }

    synchronized l<R> l(xg.f fVar, boolean z2, boolean z3, boolean z4, boolean z10) {
        this.l = fVar;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z10;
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
                xg.f fVar = this.l;
                e eVarE = this.a.e();
                k(eVarE.size() + 1);
                this.f.b(this, fVar, null);
                for (d dVar : eVarE) {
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
                    this.q.c();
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
                e eVarE = this.a.e();
                k(eVarE.size() + 1);
                this.f.b(this, this.l, this.v);
                for (d dVar : eVarE) {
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

    synchronized void r(com.bumptech.glide.request.j jVar) {
        try {
            this.b.c();
            this.a.g(jVar);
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
            (hVar.F() ? this.g : j()).execute(hVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    l(ch.a aVar, ch.a aVar2, ch.a aVar3, ch.a aVar4, m mVar, p.a aVar5, x4.g<l<?>> gVar, c cVar) {
        this.a = new e();
        this.b = th.c.a();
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
