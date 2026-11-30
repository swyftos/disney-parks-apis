package v80;

import android.content.Context;
import c90.w;
import c90.x;
import d90.m0;
import d90.n0;
import d90.u0;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
final class e extends u {
    private Provider<Executor> a;
    private Provider<Context> b;
    private Provider c;
    private Provider d;
    private Provider e;
    private Provider<String> f;
    private Provider<m0> g;
    private Provider<c90.f> h;
    private Provider<x> i;
    private Provider<b90.c> j;
    private Provider<c90.r> k;
    private Provider<c90.v> l;
    private Provider<t> m;

    private static final class b implements u.a {
        private Context a;

        private b() {
        }

        @Override // v80.u.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b setApplicationContext(Context context) {
            this.a = (Context) x80.d.b(context);
            return this;
        }

        @Override // v80.u.a
        public u build() {
            x80.d.a(this.a, Context.class);
            return new e(this.a);
        }
    }

    public static u.a q() {
        return new b();
    }

    private void u(Context context) {
        this.a = x80.a.a(k.a());
        x80.b bVarA = x80.c.a(context);
        this.b = bVarA;
        w80.j jVarA = w80.j.a(bVarA, f90.c.a(), f90.d.a());
        this.c = jVarA;
        this.d = x80.a.a(w80.l.a(this.b, jVarA));
        this.e = u0.a(this.b, d90.g.a(), d90.i.a());
        this.f = x80.a.a(d90.h.a(this.b));
        this.g = x80.a.a(n0.a(f90.c.a(), f90.d.a(), d90.j.a(), this.e, this.f));
        b90.g gVarB = b90.g.b(f90.c.a());
        this.h = gVarB;
        b90.i iVarA = b90.i.a(this.b, this.g, gVarB, f90.d.a());
        this.i = iVarA;
        Provider<Executor> provider = this.a;
        Provider provider2 = this.d;
        Provider<m0> provider3 = this.g;
        this.j = b90.d.a(provider, provider2, iVarA, provider3, provider3);
        Provider<Context> provider4 = this.b;
        Provider provider5 = this.d;
        Provider<m0> provider6 = this.g;
        this.k = c90.s.a(provider4, provider5, provider6, this.i, this.a, provider6, f90.c.a(), f90.d.a(), this.g);
        Provider<Executor> provider7 = this.a;
        Provider<m0> provider8 = this.g;
        this.l = w.a(provider7, provider8, this.i, provider8);
        this.m = x80.a.a(v.a(f90.c.a(), f90.d.a(), this.j, this.k, this.l));
    }

    @Override // v80.u
    d90.d b() {
        return (d90.d) this.g.get();
    }

    @Override // v80.u
    t n() {
        return (t) this.m.get();
    }

    private e(Context context) {
        u(context);
    }
}
