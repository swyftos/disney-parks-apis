package zg;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class k implements m, bh.h.a, p.a {
    private static final boolean i = Log.isLoggable("Engine", 2);
    private final s a;
    private final o b;
    private final bh.h c;
    private final b d;
    private final y e;
    private final c f;
    private final a g;
    private final zg.a h;

    static class a {
        final h.e a;
        final x4.g<h<?>> b = th.a.d(150, new C0342a());
        private int c;

        /* JADX INFO: renamed from: zg.k$a$a, reason: collision with other inner class name */
        class C0342a implements th.a.d<h<?>> {
            C0342a() {
            }

            @Override // th.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h<?> create() {
                a aVar = a.this;
                return new h<>(aVar.a, aVar.b);
            }
        }

        a(h.e eVar) {
            this.a = eVar;
        }

        <R> h<R> a(com.bumptech.glide.d dVar, Object obj, n nVar, xg.f fVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, j jVar, Map<Class<?>, xg.l<?>> map, boolean z, boolean z2, boolean z3, xg.h hVar, h.b<R> bVar) {
            h hVar2 = (h) sh.k.d((h) this.b.acquire());
            int i3 = this.c;
            this.c = i3 + 1;
            return hVar2.q(dVar, obj, nVar, fVar, i, i2, cls, cls2, gVar, jVar, map, z, z2, z3, hVar, bVar, i3);
        }
    }

    static class b {
        final ch.a a;
        final ch.a b;
        final ch.a c;
        final ch.a d;
        final m e;
        final p.a f;
        final x4.g<l<?>> g = th.a.d(150, new a());

        class a implements th.a.d<l<?>> {
            a() {
            }

            @Override // th.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l<?> create() {
                b bVar = b.this;
                return new l<>(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        b(ch.a aVar, ch.a aVar2, ch.a aVar3, ch.a aVar4, m mVar, p.a aVar5) {
            this.a = aVar;
            this.b = aVar2;
            this.c = aVar3;
            this.d = aVar4;
            this.e = mVar;
            this.f = aVar5;
        }

        <R> l<R> a(xg.f fVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((l) sh.k.d((l) this.g.acquire())).l(fVar, z, z2, z3, z4);
        }
    }

    private static class c implements h.e {
        private final bh.a.InterfaceC0069a a;
        private volatile bh.a b;

        c(bh.a.InterfaceC0069a interfaceC0069a) {
            this.a = interfaceC0069a;
        }

        @Override // zg.h.e
        public bh.a a() {
            if (this.b == null) {
                synchronized (this) {
                    try {
                        if (this.b == null) {
                            this.b = this.a.build();
                        }
                        if (this.b == null) {
                            this.b = new bh.b();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.b;
        }
    }

    public class d {
        private final l<?> a;
        private final com.bumptech.glide.request.j b;

        d(com.bumptech.glide.request.j jVar, l<?> lVar) {
            this.b = jVar;
            this.a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.a.r(this.b);
            }
        }
    }

    public k(bh.h hVar, bh.a.InterfaceC0069a interfaceC0069a, ch.a aVar, ch.a aVar2, ch.a aVar3, ch.a aVar4, boolean z) {
        this(hVar, interfaceC0069a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z);
    }

    private p<?> e(xg.f fVar) {
        v<?> vVarD = this.c.d(fVar);
        if (vVarD == null) {
            return null;
        }
        return vVarD instanceof p ? (p) vVarD : new p<>(vVarD, true, true, fVar, this);
    }

    private p<?> g(xg.f fVar) {
        p<?> pVarE = this.h.e(fVar);
        if (pVarE != null) {
            pVarE.b();
        }
        return pVarE;
    }

    private p<?> h(xg.f fVar) {
        p<?> pVarE = e(fVar);
        if (pVarE != null) {
            pVarE.b();
            this.h.a(fVar, pVarE);
        }
        return pVarE;
    }

    private p<?> i(n nVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        p<?> pVarG = g(nVar);
        if (pVarG != null) {
            if (i) {
                j("Loaded resource from active resources", j, nVar);
            }
            return pVarG;
        }
        p<?> pVarH = h(nVar);
        if (pVarH == null) {
            return null;
        }
        if (i) {
            j("Loaded resource from cache", j, nVar);
        }
        return pVarH;
    }

    private static void j(String str, long j, xg.f fVar) {
        LogInstrumentation.v("Engine", str + " in " + sh.g.a(j) + "ms, key: " + fVar);
    }

    private <R> d l(com.bumptech.glide.d dVar, Object obj, xg.f fVar, int i2, int i3, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, j jVar, Map<Class<?>, xg.l<?>> map, boolean z, boolean z2, xg.h hVar, boolean z3, boolean z4, boolean z10, boolean z11, com.bumptech.glide.request.j jVar2, Executor executor, n nVar, long j) {
        l<?> lVarA = this.a.a(nVar, z11);
        if (lVarA != null) {
            lVarA.b(jVar2, executor);
            if (i) {
                j("Added to existing load", j, nVar);
            }
            return new d(jVar2, lVarA);
        }
        l<R> lVarA2 = this.d.a(nVar, z3, z4, z10, z11);
        h<R> hVarA = this.g.a(dVar, obj, nVar, fVar, i2, i3, cls, cls2, gVar, jVar, map, z, z2, z11, hVar, lVarA2);
        this.a.c(nVar, lVarA2);
        lVarA2.b(jVar2, executor);
        lVarA2.s(hVarA);
        if (i) {
            j("Started new load", j, nVar);
        }
        return new d(jVar2, lVarA2);
    }

    @Override // bh.h.a
    public void a(v<?> vVar) {
        this.e.a(vVar, true);
    }

    @Override // zg.m
    public synchronized void b(l<?> lVar, xg.f fVar, p<?> pVar) {
        if (pVar != null) {
            try {
                if (pVar.e()) {
                    this.h.a(fVar, pVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.a.d(fVar, lVar);
    }

    @Override // zg.m
    public synchronized void c(l<?> lVar, xg.f fVar) {
        this.a.d(fVar, lVar);
    }

    @Override // zg.p.a
    public void d(xg.f fVar, p<?> pVar) {
        this.h.d(fVar);
        if (pVar.e()) {
            this.c.e(fVar, pVar);
        } else {
            this.e.a(pVar, false);
        }
    }

    public <R> d f(com.bumptech.glide.d dVar, Object obj, xg.f fVar, int i2, int i3, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, j jVar, Map<Class<?>, xg.l<?>> map, boolean z, boolean z2, xg.h hVar, boolean z3, boolean z4, boolean z10, boolean z11, com.bumptech.glide.request.j jVar2, Executor executor) {
        long jB = i ? sh.g.b() : 0L;
        n nVarA = this.b.a(obj, fVar, i2, i3, map, cls, cls2, hVar);
        synchronized (this) {
            try {
                p<?> pVarI = i(nVarA, z3, jB);
                if (pVarI == null) {
                    return l(dVar, obj, fVar, i2, i3, cls, cls2, gVar, jVar, map, z, z2, hVar, z3, z4, z10, z11, jVar2, executor, nVarA, jB);
                }
                jVar2.c(pVarI, xg.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void k(v<?> vVar) {
        if (!(vVar instanceof p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((p) vVar).f();
    }

    k(bh.h hVar, bh.a.InterfaceC0069a interfaceC0069a, ch.a aVar, ch.a aVar2, ch.a aVar3, ch.a aVar4, s sVar, o oVar, zg.a aVar5, b bVar, a aVar6, y yVar, boolean z) {
        this.c = hVar;
        c cVar = new c(interfaceC0069a);
        this.f = cVar;
        zg.a aVar7 = aVar5 == null ? new zg.a(z) : aVar5;
        this.h = aVar7;
        aVar7.f(this);
        this.b = oVar == null ? new o() : oVar;
        this.a = sVar == null ? new s() : sVar;
        this.d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.g = aVar6 == null ? new a(cVar) : aVar6;
        this.e = yVar == null ? new y() : yVar;
        hVar.c(this);
    }
}
