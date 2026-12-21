package com.bumptech.glide.load.engine;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Engine.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j implements l, A3.h.a, o.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f25256i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f25257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f25258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A3.h f25259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f25260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f25261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f25262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f25263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f25264h;

    /* JADX INFO: compiled from: Engine.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.e f25265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p146l0.e<h<?>> f25266b = R3.a.d(150, new C0279a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f25267c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Engine.java */
        class C0279a implements R3.a.d<h<?>> {
            C0279a() {
            }

            @Override // R3.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.f25265a, aVar.f25266b);
            }
        }

        a(h.e eVar) {
            this.f25265a = eVar;
        }

        <R> h<R> a(com.bumptech.glide.e eVar, Object obj, m mVar, p291w3.e eVar2, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p317y3.a aVar, Map<Class<?>, p291w3.l<?>> map, boolean z10, boolean z11, boolean z12, p291w3.h hVar2, h.b<R> bVar) {
            h hVar3 = (h) Q3.k.d(this.f25266b.b());
            int i12 = this.f25267c;
            this.f25267c = i12 + 1;
            return hVar3.s(eVar, obj, mVar, eVar2, i10, i11, cls, cls2, hVar, aVar, map, z10, z11, z12, hVar2, bVar, i12);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final B3.a f25269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final B3.a f25270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final B3.a f25271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final B3.a f25272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final l f25273e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final o.a f25274f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final p146l0.e<k<?>> f25275g = R3.a.d(150, new a());

        /* JADX INFO: compiled from: Engine.java */
        class a implements R3.a.d<k<?>> {
            a() {
            }

            @Override // R3.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k<?> a() {
                b bVar = b.this;
                return new k<>(bVar.f25269a, bVar.f25270b, bVar.f25271c, bVar.f25272d, bVar.f25273e, bVar.f25274f, bVar.f25275g);
            }
        }

        b(B3.a aVar, B3.a aVar2, B3.a aVar3, B3.a aVar4, l lVar, o.a aVar5) {
            this.f25269a = aVar;
            this.f25270b = aVar2;
            this.f25271c = aVar3;
            this.f25272d = aVar4;
            this.f25273e = lVar;
            this.f25274f = aVar5;
        }

        <R> k<R> a(p291w3.e eVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((k) Q3.k.d(this.f25275g.b())).l(eVar, z10, z11, z12, z13);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    private static class c implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A3.a.InterfaceC0001a f25277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile A3.a f25278b;

        c(A3.a.InterfaceC0001a interfaceC0001a) {
            this.f25277a = interfaceC0001a;
        }

        @Override // com.bumptech.glide.load.engine.h.e
        public A3.a a() {
            if (this.f25278b == null) {
                synchronized (this) {
                    try {
                        if (this.f25278b == null) {
                            this.f25278b = this.f25277a.build();
                        }
                        if (this.f25278b == null) {
                            this.f25278b = new A3.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f25278b;
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k<?> f25279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final M3.j f25280b;

        d(M3.j jVar, k<?> kVar) {
            this.f25280b = jVar;
            this.f25279a = kVar;
        }

        public void a() {
            synchronized (j.this) {
                this.f25279a.r(this.f25280b);
            }
        }
    }

    public j(A3.h hVar, A3.a.InterfaceC0001a interfaceC0001a, B3.a aVar, B3.a aVar2, B3.a aVar3, B3.a aVar4, boolean z10) {
        this(hVar, interfaceC0001a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z10);
    }

    private o<?> f(p291w3.e eVar) {
        p317y3.c<?> cVarC = this.f25259c.c(eVar);
        if (cVarC == null) {
            return null;
        }
        return cVarC instanceof o ? (o) cVarC : new o<>(cVarC, true, true, eVar, this);
    }

    private o<?> h(p291w3.e eVar) {
        o<?> oVarE = this.f25264h.e(eVar);
        if (oVarE != null) {
            oVarE.a();
        }
        return oVarE;
    }

    private o<?> i(p291w3.e eVar) {
        o<?> oVarF = f(eVar);
        if (oVarF != null) {
            oVarF.a();
            this.f25264h.a(eVar, oVarF);
        }
        return oVarF;
    }

    private o<?> j(m mVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        o<?> oVarH = h(mVar);
        if (oVarH != null) {
            if (f25256i) {
                k("Loaded resource from active resources", j10, mVar);
            }
            return oVarH;
        }
        o<?> oVarI = i(mVar);
        if (oVarI == null) {
            return null;
        }
        if (f25256i) {
            k("Loaded resource from cache", j10, mVar);
        }
        return oVarI;
    }

    private static void k(String str, long j10, p291w3.e eVar) {
        Log.v("Engine", str + " in " + Q3.g.a(j10) + "ms, key: " + eVar);
    }

    private <R> d m(com.bumptech.glide.e eVar, Object obj, p291w3.e eVar2, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p317y3.a aVar, Map<Class<?>, p291w3.l<?>> map, boolean z10, boolean z11, p291w3.h hVar2, boolean z12, boolean z13, boolean z14, boolean z15, M3.j jVar, Executor executor, m mVar, long j10) {
        k<?> kVarA = this.f25257a.a(mVar, z15);
        if (kVarA != null) {
            kVarA.d(jVar, executor);
            if (f25256i) {
                k("Added to existing load", j10, mVar);
            }
            return new d(jVar, kVarA);
        }
        k<R> kVarA2 = this.f25260d.a(mVar, z12, z13, z14, z15);
        h<R> hVarA = this.f25263g.a(eVar, obj, mVar, eVar2, i10, i11, cls, cls2, hVar, aVar, map, z10, z11, z15, hVar2, kVarA2);
        this.f25257a.c(mVar, kVarA2);
        kVarA2.d(jVar, executor);
        kVarA2.s(hVarA);
        if (f25256i) {
            k("Started new load", j10, mVar);
        }
        return new d(jVar, kVarA2);
    }

    @Override // A3.h.a
    public void a(p317y3.c<?> cVar) {
        this.f25261e.a(cVar, true);
    }

    @Override // com.bumptech.glide.load.engine.o.a
    public void b(p291w3.e eVar, o<?> oVar) {
        this.f25264h.d(eVar);
        if (oVar.f()) {
            this.f25259c.d(eVar, oVar);
        } else {
            this.f25261e.a(oVar, false);
        }
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void c(k<?> kVar, p291w3.e eVar, o<?> oVar) {
        if (oVar != null) {
            try {
                if (oVar.f()) {
                    this.f25264h.a(eVar, oVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25257a.d(eVar, kVar);
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void d(k<?> kVar, p291w3.e eVar) {
        this.f25257a.d(eVar, kVar);
    }

    public void e() {
        this.f25262f.a().clear();
    }

    public <R> d g(com.bumptech.glide.e eVar, Object obj, p291w3.e eVar2, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, p317y3.a aVar, Map<Class<?>, p291w3.l<?>> map, boolean z10, boolean z11, p291w3.h hVar2, boolean z12, boolean z13, boolean z14, boolean z15, M3.j jVar, Executor executor) {
        long jB = f25256i ? Q3.g.b() : 0L;
        m mVarA = this.f25258b.a(obj, eVar2, i10, i11, map, cls, cls2, hVar2);
        synchronized (this) {
            try {
                o<?> oVarJ = j(mVarA, z12, jB);
                if (oVarJ == null) {
                    return m(eVar, obj, eVar2, i10, i11, cls, cls2, hVar, aVar, map, z10, z11, hVar2, z12, z13, z14, z15, jVar, executor, mVarA, jB);
                }
                jVar.b(oVarJ, p291w3.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(p317y3.c<?> cVar) {
        if (!(cVar instanceof o)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((o) cVar).g();
    }

    j(A3.h hVar, A3.a.InterfaceC0001a interfaceC0001a, B3.a aVar, B3.a aVar2, B3.a aVar3, B3.a aVar4, p pVar, n nVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, u uVar, boolean z10) {
        this.f25259c = hVar;
        c cVar = new c(interfaceC0001a);
        this.f25262f = cVar;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z10) : aVar5;
        this.f25264h = aVar7;
        aVar7.f(this);
        this.f25258b = nVar == null ? new n() : nVar;
        this.f25257a = pVar == null ? new p() : pVar;
        this.f25260d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f25263g = aVar6 == null ? new a(cVar) : aVar6;
        this.f25261e = uVar == null ? new u() : uVar;
        hVar.e(this);
    }
}
