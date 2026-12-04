package com.bumptech.glide.load.engine;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Engine.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements l, B3.h.a, o.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f15778i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f15779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f15780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B3.h f15781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f15782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f15783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f15784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f15785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f15786h;

    /* JADX INFO: compiled from: Engine.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.e f15787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p062m0.e<h<?>> f15788b = S3.a.d(150, new C0158a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f15789c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Engine.java */
        class C0158a implements S3.a.d<h<?>> {
            C0158a() {
            }

            @Override // S3.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.f15787a, aVar.f15788b);
            }
        }

        a(h.e eVar) {
            this.f15787a = eVar;
        }

        <R> h<R> a(com.bumptech.glide.e eVar, Object obj, m mVar, p116x3.e eVar2, int i5, int i6, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p126z3.a aVar, Map<Class<?>, p116x3.l<?>> map, boolean z4, boolean z5, boolean z6, p116x3.h hVar2, h.b<R> bVar) {
            h hVar3 = (h) R3.k.d(this.f15788b.b());
            int i7 = this.f15789c;
            this.f15789c = i7 + 1;
            return hVar3.s(eVar, obj, mVar, eVar2, i5, i6, cls, cls2, hVar, aVar, map, z4, z5, z6, hVar2, bVar, i7);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C3.a f15791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final C3.a f15792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final C3.a f15793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final C3.a f15794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final l f15795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final o.a f15796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final p062m0.e<k<?>> f15797g = S3.a.d(150, new a());

        /* JADX INFO: compiled from: Engine.java */
        class a implements S3.a.d<k<?>> {
            a() {
            }

            @Override // S3.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k<?> a() {
                b bVar = b.this;
                return new k<>(bVar.f15791a, bVar.f15792b, bVar.f15793c, bVar.f15794d, bVar.f15795e, bVar.f15796f, bVar.f15797g);
            }
        }

        b(C3.a aVar, C3.a aVar2, C3.a aVar3, C3.a aVar4, l lVar, o.a aVar5) {
            this.f15791a = aVar;
            this.f15792b = aVar2;
            this.f15793c = aVar3;
            this.f15794d = aVar4;
            this.f15795e = lVar;
            this.f15796f = aVar5;
        }

        <R> k<R> a(p116x3.e eVar, boolean z4, boolean z5, boolean z6, boolean z7) {
            return ((k) R3.k.d(this.f15797g.b())).l(eVar, z4, z5, z6, z7);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    private static class c implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final B3.a.InterfaceC0001a f15799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile B3.a f15800b;

        c(B3.a.InterfaceC0001a interfaceC0001a) {
            this.f15799a = interfaceC0001a;
        }

        @Override // com.bumptech.glide.load.engine.h.e
        public B3.a a() {
            if (this.f15800b == null) {
                synchronized (this) {
                    try {
                        if (this.f15800b == null) {
                            this.f15800b = this.f15799a.build();
                        }
                        if (this.f15800b == null) {
                            this.f15800b = new B3.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f15800b;
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k<?> f15801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final N3.j f15802b;

        d(N3.j jVar, k<?> kVar) {
            this.f15802b = jVar;
            this.f15801a = kVar;
        }

        public void a() {
            synchronized (j.this) {
                this.f15801a.r(this.f15802b);
            }
        }
    }

    public j(B3.h hVar, B3.a.InterfaceC0001a interfaceC0001a, C3.a aVar, C3.a aVar2, C3.a aVar3, C3.a aVar4, boolean z4) {
        this(hVar, interfaceC0001a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z4);
    }

    private o<?> f(p116x3.e eVar) {
        p126z3.c<?> cVarC = this.f15781c.c(eVar);
        if (cVarC == null) {
            return null;
        }
        return cVarC instanceof o ? (o) cVarC : new o<>(cVarC, true, true, eVar, this);
    }

    private o<?> h(p116x3.e eVar) {
        o<?> oVarE = this.f15786h.e(eVar);
        if (oVarE != null) {
            oVarE.a();
        }
        return oVarE;
    }

    private o<?> i(p116x3.e eVar) {
        o<?> oVarF = f(eVar);
        if (oVarF != null) {
            oVarF.a();
            this.f15786h.a(eVar, oVarF);
        }
        return oVarF;
    }

    private o<?> j(m mVar, boolean z4, long j5) {
        if (!z4) {
            return null;
        }
        o<?> oVarH = h(mVar);
        if (oVarH != null) {
            if (f15778i) {
                k("Loaded resource from active resources", j5, mVar);
            }
            return oVarH;
        }
        o<?> oVarI = i(mVar);
        if (oVarI == null) {
            return null;
        }
        if (f15778i) {
            k("Loaded resource from cache", j5, mVar);
        }
        return oVarI;
    }

    private static void k(String str, long j5, p116x3.e eVar) {
        Log.v("Engine", str + " in " + R3.g.a(j5) + "ms, key: " + eVar);
    }

    private <R> d m(com.bumptech.glide.e eVar, Object obj, p116x3.e eVar2, int i5, int i6, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p126z3.a aVar, Map<Class<?>, p116x3.l<?>> map, boolean z4, boolean z5, p116x3.h hVar2, boolean z6, boolean z7, boolean z8, boolean z9, N3.j jVar, Executor executor, m mVar, long j5) {
        k<?> kVarA = this.f15779a.a(mVar, z9);
        if (kVarA != null) {
            kVarA.d(jVar, executor);
            if (f15778i) {
                k("Added to existing load", j5, mVar);
            }
            return new d(jVar, kVarA);
        }
        k<R> kVarA2 = this.f15782d.a(mVar, z6, z7, z8, z9);
        h<R> hVarA = this.f15785g.a(eVar, obj, mVar, eVar2, i5, i6, cls, cls2, hVar, aVar, map, z4, z5, z9, hVar2, kVarA2);
        this.f15779a.c(mVar, kVarA2);
        kVarA2.d(jVar, executor);
        kVarA2.s(hVarA);
        if (f15778i) {
            k("Started new load", j5, mVar);
        }
        return new d(jVar, kVarA2);
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void a(k<?> kVar, p116x3.e eVar, o<?> oVar) {
        if (oVar != null) {
            try {
                if (oVar.f()) {
                    this.f15786h.a(eVar, oVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f15779a.d(eVar, kVar);
    }

    @Override // com.bumptech.glide.load.engine.o.a
    public void b(p116x3.e eVar, o<?> oVar) {
        this.f15786h.d(eVar);
        if (oVar.f()) {
            this.f15781c.e(eVar, oVar);
        } else {
            this.f15783e.a(oVar, false);
        }
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void c(k<?> kVar, p116x3.e eVar) {
        this.f15779a.d(eVar, kVar);
    }

    @Override // B3.h.a
    public void d(p126z3.c<?> cVar) {
        this.f15783e.a(cVar, true);
    }

    public void e() {
        this.f15784f.a().clear();
    }

    public <R> d g(com.bumptech.glide.e eVar, Object obj, p116x3.e eVar2, int i5, int i6, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p126z3.a aVar, Map<Class<?>, p116x3.l<?>> map, boolean z4, boolean z5, p116x3.h hVar2, boolean z6, boolean z7, boolean z8, boolean z9, N3.j jVar, Executor executor) {
        long jB = f15778i ? R3.g.b() : 0L;
        m mVarA = this.f15780b.a(obj, eVar2, i5, i6, map, cls, cls2, hVar2);
        synchronized (this) {
            try {
                o<?> oVarJ = j(mVarA, z6, jB);
                if (oVarJ == null) {
                    return m(eVar, obj, eVar2, i5, i6, cls, cls2, hVar, aVar, map, z4, z5, hVar2, z6, z7, z8, z9, jVar, executor, mVarA, jB);
                }
                jVar.c(oVarJ, p116x3.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(p126z3.c<?> cVar) {
        if (!(cVar instanceof o)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((o) cVar).g();
    }

    j(B3.h hVar, B3.a.InterfaceC0001a interfaceC0001a, C3.a aVar, C3.a aVar2, C3.a aVar3, C3.a aVar4, p pVar, n nVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, u uVar, boolean z4) {
        this.f15781c = hVar;
        c cVar = new c(interfaceC0001a);
        this.f15784f = cVar;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z4) : aVar5;
        this.f15786h = aVar7;
        aVar7.f(this);
        this.f15780b = nVar == null ? new n() : nVar;
        this.f15779a = pVar == null ? new p() : pVar;
        this.f15782d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f15785g = aVar6 == null ? new a(cVar) : aVar6;
        this.f15783e = uVar == null ? new u() : uVar;
        hVar.d(this);
    }
}
