package wg;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class k implements m, yg.h.a, p.a {
    private static final boolean i = Log.isLoggable("Engine", 2);
    private final s a;
    private final o b;
    private final yg.h c;
    private final b d;
    private final y e;
    private final c f;
    private final a g;
    private final wg.a h;

    static class a {
        final h.e a;
        final t4.g<h<?>> b = qh.a.d(150, new C0300a());
        private int c;

        /* JADX INFO: renamed from: wg.k$a$a, reason: collision with other inner class name */
        class C0300a implements qh.a.d<h<?>> {
            C0300a() {
            }

            @Override // qh.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h<?> create() {
                a aVar = a.this;
                return new h<>(aVar.a, aVar.b);
            }
        }

        a(h.e eVar) {
            this.a = eVar;
        }

        <R> h<R> a(com.bumptech.glide.d dVar, Object obj, n nVar, ug.f fVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.j jVar, j jVar2, Map<Class<?>, ug.m<?>> map, boolean z, boolean z2, boolean z3, ug.i iVar, h.b<R> bVar) {
            h hVar = (h) ph.k.e((h) this.b.a());
            int i3 = this.c;
            this.c = i3 + 1;
            return hVar.q(dVar, obj, nVar, fVar, i, i2, cls, cls2, jVar, jVar2, map, z, z2, z3, iVar, bVar, i3);
        }
    }

    static class b {
        final zg.a a;
        final zg.a b;
        final zg.a c;
        final zg.a d;
        final m e;
        final p.a f;
        final t4.g<l<?>> g = qh.a.d(150, new a());

        class a implements qh.a.d<l<?>> {
            a() {
            }

            @Override // qh.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l<?> create() {
                b bVar = b.this;
                return new l<>(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        b(zg.a aVar, zg.a aVar2, zg.a aVar3, zg.a aVar4, m mVar, p.a aVar5) {
            this.a = aVar;
            this.b = aVar2;
            this.c = aVar3;
            this.d = aVar4;
            this.e = mVar;
            this.f = aVar5;
        }

        <R> l<R> a(ug.f fVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((l) ph.k.e((l) this.g.a())).l(fVar, z, z2, z3, z4);
        }
    }

    private static class c implements h.e {
        private final yg.a.InterfaceC0312a a;
        private volatile yg.a b;

        c(yg.a.InterfaceC0312a interfaceC0312a) {
            this.a = interfaceC0312a;
        }

        @Override // wg.h.e
        public yg.a a() {
            if (this.b == null) {
                synchronized (this) {
                    try {
                        if (this.b == null) {
                            this.b = this.a.build();
                        }
                        if (this.b == null) {
                            this.b = new yg.b();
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
        private final com.bumptech.glide.request.h b;

        d(com.bumptech.glide.request.h hVar, l<?> lVar) {
            this.b = hVar;
            this.a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.a.r(this.b);
            }
        }
    }

    public k(yg.h hVar, yg.a.InterfaceC0312a interfaceC0312a, zg.a aVar, zg.a aVar2, zg.a aVar3, zg.a aVar4, boolean z) {
        this(hVar, interfaceC0312a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z);
    }

    private p<?> e(ug.f fVar) {
        v<?> vVarE = this.c.e(fVar);
        if (vVarE == null) {
            return null;
        }
        return vVarE instanceof p ? (p) vVarE : new p<>(vVarE, true, true, fVar, this);
    }

    private p<?> g(ug.f fVar) {
        p<?> pVarE = this.h.e(fVar);
        if (pVarE != null) {
            pVarE.c();
        }
        return pVarE;
    }

    private p<?> h(ug.f fVar) {
        p<?> pVarE = e(fVar);
        if (pVarE != null) {
            pVarE.c();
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

    private static void j(String str, long j, ug.f fVar) {
        LogInstrumentation.v("Engine", str + " in " + ph.g.a(j) + "ms, key: " + fVar);
    }

    private <R> d l(com.bumptech.glide.d dVar, Object obj, ug.f fVar, int i2, int i3, Class<?> cls, Class<R> cls2, com.bumptech.glide.j jVar, j jVar2, Map<Class<?>, ug.m<?>> map, boolean z, boolean z2, ug.i iVar, boolean z3, boolean z4, boolean z5, boolean z10, com.bumptech.glide.request.h hVar, Executor executor, n nVar, long j) {
        l<?> lVarA = this.a.a(nVar, z10);
        if (lVarA != null) {
            lVarA.b(hVar, executor);
            if (i) {
                j("Added to existing load", j, nVar);
            }
            return new d(hVar, lVarA);
        }
        l<R> lVarA2 = this.d.a(nVar, z3, z4, z5, z10);
        h<R> hVarA = this.g.a(dVar, obj, nVar, fVar, i2, i3, cls, cls2, jVar, jVar2, map, z, z2, z10, iVar, lVarA2);
        this.a.c(nVar, lVarA2);
        lVarA2.b(hVar, executor);
        lVarA2.s(hVarA);
        if (i) {
            j("Started new load", j, nVar);
        }
        return new d(hVar, lVarA2);
    }

    @Override // yg.h.a
    public void a(v<?> vVar) {
        this.e.a(vVar, true);
    }

    @Override // wg.p.a
    public void b(ug.f fVar, p<?> pVar) {
        this.h.d(fVar);
        if (pVar.e()) {
            this.c.d(fVar, pVar);
        } else {
            this.e.a(pVar, false);
        }
    }

    @Override // wg.m
    public synchronized void c(l<?> lVar, ug.f fVar) {
        this.a.d(fVar, lVar);
    }

    @Override // wg.m
    public synchronized void d(l<?> lVar, ug.f fVar, p<?> pVar) {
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

    public <R> d f(com.bumptech.glide.d dVar, Object obj, ug.f fVar, int i2, int i3, Class<?> cls, Class<R> cls2, com.bumptech.glide.j jVar, j jVar2, Map<Class<?>, ug.m<?>> map, boolean z, boolean z2, ug.i iVar, boolean z3, boolean z4, boolean z5, boolean z10, com.bumptech.glide.request.h hVar, Executor executor) {
        long jB = i ? ph.g.b() : 0L;
        n nVarA = this.b.a(obj, fVar, i2, i3, map, cls, cls2, iVar);
        synchronized (this) {
            try {
                p<?> pVarI = i(nVarA, z3, jB);
                if (pVarI == null) {
                    return l(dVar, obj, fVar, i2, i3, cls, cls2, jVar, jVar2, map, z, z2, iVar, z3, z4, z5, z10, hVar, executor, nVarA, jB);
                }
                hVar.c(pVarI, ug.a.MEMORY_CACHE, false);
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

    k(yg.h hVar, yg.a.InterfaceC0312a interfaceC0312a, zg.a aVar, zg.a aVar2, zg.a aVar3, zg.a aVar4, s sVar, o oVar, wg.a aVar5, b bVar, a aVar6, y yVar, boolean z) {
        this.c = hVar;
        c cVar = new c(interfaceC0312a);
        this.f = cVar;
        wg.a aVar7 = aVar5 == null ? new wg.a(z) : aVar5;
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
