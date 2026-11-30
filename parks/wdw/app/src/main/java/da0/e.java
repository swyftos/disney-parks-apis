package da0;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import ka0.w;
import ka0.x;
import la0.m0;
import la0.n0;
import la0.u0;

/* JADX INFO: loaded from: classes30.dex */
final class e extends u {
    private Provider<Executor> a;
    private Provider<Context> b;
    private Provider c;
    private Provider d;
    private Provider e;
    private Provider<String> f;
    private Provider<m0> g;
    private Provider<ka0.f> h;
    private Provider<x> i;
    private Provider<ja0.c> j;
    private Provider<ka0.r> k;
    private Provider<ka0.v> l;
    private Provider<t> m;

    private static final class b implements u.a {
        private Context a;

        private b() {
        }

        @Override // da0.u.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b setApplicationContext(Context context) {
            this.a = (Context) fa0.d.b(context);
            return this;
        }

        @Override // da0.u.a
        public u build() {
            fa0.d.a(this.a, Context.class);
            return new e(this.a);
        }
    }

    private void E(Context context) {
        this.a = fa0.a.a(k.a());
        fa0.b bVarA = fa0.c.a(context);
        this.b = bVarA;
        ea0.j jVarA = ea0.j.a(bVarA, na0.c.a(), na0.d.a());
        this.c = jVarA;
        this.d = fa0.a.a(ea0.l.a(this.b, jVarA));
        this.e = u0.a(this.b, la0.g.a(), la0.i.a());
        this.f = fa0.a.a(la0.h.a(this.b));
        this.g = fa0.a.a(n0.a(na0.c.a(), na0.d.a(), la0.j.a(), this.e, this.f));
        ja0.g gVarB = ja0.g.b(na0.c.a());
        this.h = gVarB;
        ja0.i iVarA = ja0.i.a(this.b, this.g, gVarB, na0.d.a());
        this.i = iVarA;
        Provider<Executor> provider = this.a;
        Provider provider2 = this.d;
        Provider<m0> provider3 = this.g;
        this.j = ja0.d.a(provider, provider2, iVarA, provider3, provider3);
        Provider<Context> provider4 = this.b;
        Provider provider5 = this.d;
        Provider<m0> provider6 = this.g;
        this.k = ka0.s.a(provider4, provider5, provider6, this.i, this.a, provider6, na0.c.a(), na0.d.a(), this.g);
        Provider<Executor> provider7 = this.a;
        Provider<m0> provider8 = this.g;
        this.l = w.a(provider7, provider8, this.i, provider8);
        this.m = fa0.a.a(v.a(na0.c.a(), na0.d.a(), this.j, this.k, this.l));
    }

    public static u.a q() {
        return new b();
    }

    @Override // da0.u
    la0.d b() {
        return (la0.d) this.g.get();
    }

    @Override // da0.u
    t n() {
        return (t) this.m.get();
    }

    private e(Context context) {
        E(context);
    }
}
