package wg;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
class z implements f, f.a {
    private final g<?> a;
    private final f.a b;
    private volatile int c;
    private volatile c d;
    private volatile Object e;
    private volatile ah.o.a<?> f;
    private volatile d g;

    class a implements com.bumptech.glide.load.data.d.a<Object> {
        final /* synthetic */ ah.o.a a;

        a(ah.o.a aVar) {
            this.a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void e(Object obj) {
            if (z.this.g(this.a)) {
                z.this.h(this.a, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Exception exc) {
            if (z.this.g(this.a)) {
                z.this.i(this.a, exc);
            }
        }
    }

    z(g<?> gVar, f.a aVar) {
        this.a = gVar;
        this.b = aVar;
    }

    private boolean e(Object obj) throws Throwable {
        Throwable th2;
        long jB = ph.g.b();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.e<T> eVarO = this.a.o(obj);
            Object objA = eVarO.a();
            ug.d<X> dVarQ = this.a.q(objA);
            e eVar = new e(dVarQ, objA, this.a.k());
            d dVar = new d(this.f.a, this.a.p());
            yg.a aVarD = this.a.d();
            aVarD.b(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                LogInstrumentation.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + dVarQ + ", duration: " + ph.g.a(jB));
            }
            if (aVarD.a(dVar) != null) {
                this.g = dVar;
                this.d = new c(Collections.singletonList(this.f.a), this.a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                LogInstrumentation.d("SourceGenerator", "Attempt to write: " + this.g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.b.b(this.f.a, eVarO.a(), this.f.c, this.f.c.c(), this.f.a);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z = true;
                if (z) {
                    throw th2;
                }
                this.f.c.b();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    private boolean f() {
        return this.c < this.a.g().size();
    }

    private void j(ah.o.a<?> aVar) {
        this.f.c.d(this.a.l(), new a(aVar));
    }

    @Override // wg.f
    public boolean a() {
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!e(obj)) {
                    return true;
                }
            } catch (IOException e) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    LogInstrumentation.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
                }
            }
        }
        if (this.d != null && this.d.a()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && f()) {
            List<ah.o.a<?>> listG = this.a.g();
            int i = this.c;
            this.c = i + 1;
            this.f = listG.get(i);
            if (this.f != null && (this.a.e().c(this.f.c.c()) || this.a.u(this.f.c.a()))) {
                j(this.f);
                z = true;
            }
        }
        return z;
    }

    @Override // wg.f.a
    public void b(ug.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, ug.a aVar, ug.f fVar2) {
        this.b.b(fVar, obj, dVar, this.f.c.c(), fVar);
    }

    @Override // wg.f.a
    public void c(ug.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, ug.a aVar) {
        this.b.c(fVar, exc, dVar, this.f.c.c());
    }

    @Override // wg.f
    public void cancel() {
        ah.o.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // wg.f.a
    public void d() {
        throw new UnsupportedOperationException();
    }

    boolean g(ah.o.a<?> aVar) {
        ah.o.a<?> aVar2 = this.f;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(ah.o.a<?> aVar, Object obj) {
        j jVarE = this.a.e();
        if (obj != null && jVarE.c(aVar.c.c())) {
            this.e = obj;
            this.b.d();
        } else {
            f.a aVar2 = this.b;
            ug.f fVar = aVar.a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.c;
            aVar2.b(fVar, obj, dVar, dVar.c(), this.g);
        }
    }

    void i(ah.o.a<?> aVar, Exception exc) {
        f.a aVar2 = this.b;
        d dVar = this.g;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.c;
        aVar2.c(dVar, exc, dVar2, dVar2.c());
    }
}
