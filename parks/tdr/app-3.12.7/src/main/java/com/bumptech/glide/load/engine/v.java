package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SourceGenerator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class v implements f, f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<?> f25363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f25364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f25365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile c f25366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f25367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile C3.o.a<?> f25368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile d f25369g;

    /* JADX INFO: compiled from: SourceGenerator.java */
    class a implements com.bumptech.glide.load.data.d.a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3.o.a f25370a;

        a(C3.o.a aVar) {
            this.f25370a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (v.this.f(this.f25370a)) {
                v.this.h(this.f25370a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (v.this.f(this.f25370a)) {
                v.this.g(this.f25370a, obj);
            }
        }
    }

    v(g<?> gVar, f.a aVar) {
        this.f25363a = gVar;
        this.f25364b = aVar;
    }

    private boolean c(Object obj) throws Throwable {
        Throwable th;
        long jB = Q3.g.b();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.e<T> eVarO = this.f25363a.o(obj);
            Object objA = eVarO.a();
            p291w3.d<X> dVarQ = this.f25363a.q(objA);
            e eVar = new e(dVarQ, objA, this.f25363a.k());
            d dVar = new d(this.f25368f.f951a, this.f25363a.p());
            A3.a aVarD = this.f25363a.d();
            aVarD.a(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + dVarQ + ", duration: " + Q3.g.a(jB));
            }
            if (aVarD.b(dVar) != null) {
                this.f25369g = dVar;
                this.f25366d = new c(Collections.singletonList(this.f25368f.f951a), this.f25363a, this);
                this.f25368f.f953c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f25369g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f25364b.b(this.f25368f.f951a, eVarO.a(), this.f25368f.f953c, this.f25368f.f953c.d(), this.f25368f.f951a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (z10) {
                    throw th;
                }
                this.f25368f.f953c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean e() {
        return this.f25365c < this.f25363a.g().size();
    }

    private void j(C3.o.a<?> aVar) {
        this.f25368f.f953c.e(this.f25363a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(p291w3.e eVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, p291w3.a aVar) {
        this.f25364b.a(eVar, exc, dVar, this.f25368f.f953c.d());
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b(p291w3.e eVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, p291w3.a aVar, p291w3.e eVar2) {
        this.f25364b.b(eVar, obj, dVar, this.f25368f.f953c.d(), eVar);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        C3.o.a<?> aVar = this.f25368f;
        if (aVar != null) {
            aVar.f953c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean d() {
        if (this.f25367e != null) {
            Object obj = this.f25367e;
            this.f25367e = null;
            try {
                if (!c(obj)) {
                    return true;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e10);
                }
            }
        }
        if (this.f25366d != null && this.f25366d.d()) {
            return true;
        }
        this.f25366d = null;
        this.f25368f = null;
        boolean z10 = false;
        while (!z10 && e()) {
            List<C3.o.a<?>> listG = this.f25363a.g();
            int i10 = this.f25365c;
            this.f25365c = i10 + 1;
            this.f25368f = listG.get(i10);
            if (this.f25368f != null && (this.f25363a.e().c(this.f25368f.f953c.d()) || this.f25363a.u(this.f25368f.f953c.a()))) {
                j(this.f25368f);
                z10 = true;
            }
        }
        return z10;
    }

    boolean f(C3.o.a<?> aVar) {
        C3.o.a<?> aVar2 = this.f25368f;
        return aVar2 != null && aVar2 == aVar;
    }

    void g(C3.o.a<?> aVar, Object obj) {
        p317y3.a aVarE = this.f25363a.e();
        if (obj != null && aVarE.c(aVar.f953c.d())) {
            this.f25367e = obj;
            this.f25364b.i();
        } else {
            f.a aVar2 = this.f25364b;
            p291w3.e eVar = aVar.f951a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.f953c;
            aVar2.b(eVar, obj, dVar, dVar.d(), this.f25369g);
        }
    }

    void h(C3.o.a<?> aVar, Exception exc) {
        f.a aVar2 = this.f25364b;
        d dVar = this.f25369g;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.f953c;
        aVar2.a(dVar, exc, dVar2, dVar2.d());
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void i() {
        throw new UnsupportedOperationException();
    }
}
