package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SourceGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class v implements f, f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<?> f15885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f15886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f15887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile c f15888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f15889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile D3.o.a<?> f15890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile d f15891g;

    /* JADX INFO: compiled from: SourceGenerator.java */
    class a implements com.bumptech.glide.load.data.d.a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ D3.o.a f15892a;

        a(D3.o.a aVar) {
            this.f15892a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (v.this.f(this.f15892a)) {
                v.this.h(this.f15892a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (v.this.f(this.f15892a)) {
                v.this.g(this.f15892a, obj);
            }
        }
    }

    v(g<?> gVar, f.a aVar) {
        this.f15885a = gVar;
        this.f15886b = aVar;
    }

    private boolean c(Object obj) throws Throwable {
        Throwable th;
        long jB = R3.g.b();
        boolean z4 = false;
        try {
            com.bumptech.glide.load.data.e<T> eVarO = this.f15885a.o(obj);
            Object objA = eVarO.a();
            p116x3.d<X> dVarQ = this.f15885a.q(objA);
            e eVar = new e(dVarQ, objA, this.f15885a.k());
            d dVar = new d(this.f15890f.f732a, this.f15885a.p());
            B3.a aVarD = this.f15885a.d();
            aVarD.b(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + dVarQ + ", duration: " + R3.g.a(jB));
            }
            if (aVarD.a(dVar) != null) {
                this.f15891g = dVar;
                this.f15888d = new c(Collections.singletonList(this.f15890f.f732a), this.f15885a, this);
                this.f15890f.f734c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f15891g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f15886b.a(this.f15890f.f732a, eVarO.a(), this.f15890f.f734c, this.f15890f.f734c.d(), this.f15890f.f732a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z4 = true;
                if (z4) {
                    throw th;
                }
                this.f15890f.f734c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean e() {
        return this.f15887c < this.f15885a.g().size();
    }

    private void j(D3.o.a<?> aVar) {
        this.f15890f.f734c.e(this.f15885a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(p116x3.e eVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, p116x3.a aVar, p116x3.e eVar2) {
        this.f15886b.a(eVar, obj, dVar, this.f15890f.f734c.d(), eVar);
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b(p116x3.e eVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, p116x3.a aVar) {
        this.f15886b.b(eVar, exc, dVar, this.f15890f.f734c.d());
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        D3.o.a<?> aVar = this.f15890f;
        if (aVar != null) {
            aVar.f734c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean d() {
        if (this.f15889e != null) {
            Object obj = this.f15889e;
            this.f15889e = null;
            try {
                if (!c(obj)) {
                    return true;
                }
            } catch (IOException e5) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e5);
                }
            }
        }
        if (this.f15888d != null && this.f15888d.d()) {
            return true;
        }
        this.f15888d = null;
        this.f15890f = null;
        boolean z4 = false;
        while (!z4 && e()) {
            List<D3.o.a<?>> listG = this.f15885a.g();
            int i5 = this.f15887c;
            this.f15887c = i5 + 1;
            this.f15890f = listG.get(i5);
            if (this.f15890f != null && (this.f15885a.e().c(this.f15890f.f734c.d()) || this.f15885a.u(this.f15890f.f734c.a()))) {
                j(this.f15890f);
                z4 = true;
            }
        }
        return z4;
    }

    boolean f(D3.o.a<?> aVar) {
        D3.o.a<?> aVar2 = this.f15890f;
        return aVar2 != null && aVar2 == aVar;
    }

    void g(D3.o.a<?> aVar, Object obj) {
        p126z3.a aVarE = this.f15885a.e();
        if (obj != null && aVarE.c(aVar.f734c.d())) {
            this.f15889e = obj;
            this.f15886b.i();
        } else {
            f.a aVar2 = this.f15886b;
            p116x3.e eVar = aVar.f732a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.f734c;
            aVar2.a(eVar, obj, dVar, dVar.d(), this.f15891g);
        }
    }

    void h(D3.o.a<?> aVar, Exception exc) {
        f.a aVar2 = this.f15886b;
        d dVar = this.f15891g;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.f734c;
        aVar2.b(dVar, exc, dVar2, dVar2.d());
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void i() {
        throw new UnsupportedOperationException();
    }
}
