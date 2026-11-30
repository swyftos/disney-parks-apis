package m90;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import t90.w;
import t90.x;
import u90.m0;
import u90.n0;
import u90.u0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class e extends u {
    private Provider<Executor> a;
    private Provider<Context> b;
    private Provider c;
    private Provider d;
    private Provider e;
    private Provider<String> f;
    private Provider<m0> g;
    private Provider<t90.f> h;
    private Provider<x> i;
    private Provider<s90.c> j;
    private Provider<t90.r> k;
    private Provider<t90.v> l;
    private Provider<t> m;

    private static final class b implements u.a {
        private Context a;

        private b() {
        }

        @Override // m90.u.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b setApplicationContext(Context context) {
            this.a = (Context) o90.d.b(context);
            return this;
        }

        @Override // m90.u.a
        public u build() {
            o90.d.a(this.a, Context.class);
            return new e(this.a);
        }
    }

    public static u.a f() {
        return new b();
    }

    private void i(Context context) {
        this.a = o90.a.a(k.a());
        o90.b bVarA = o90.c.a(context);
        this.b = bVarA;
        n90.j jVarA = n90.j.a(bVarA, w90.c.a(), w90.d.a());
        this.c = jVarA;
        this.d = o90.a.a(n90.l.a(this.b, jVarA));
        this.e = u0.a(this.b, u90.g.a(), u90.i.a());
        this.f = o90.a.a(u90.h.a(this.b));
        this.g = o90.a.a(n0.a(w90.c.a(), w90.d.a(), u90.j.a(), this.e, this.f));
        s90.g gVarB = s90.g.b(w90.c.a());
        this.h = gVarB;
        s90.i iVarA = s90.i.a(this.b, this.g, gVarB, w90.d.a());
        this.i = iVarA;
        Provider<Executor> provider = this.a;
        Provider provider2 = this.d;
        Provider<m0> provider3 = this.g;
        this.j = s90.d.a(provider, provider2, iVarA, provider3, provider3);
        Provider<Context> provider4 = this.b;
        Provider provider5 = this.d;
        Provider<m0> provider6 = this.g;
        this.k = t90.s.a(provider4, provider5, provider6, this.i, this.a, provider6, w90.c.a(), w90.d.a(), this.g);
        Provider<Executor> provider7 = this.a;
        Provider<m0> provider8 = this.g;
        this.l = w.a(provider7, provider8, this.i, provider8);
        this.m = o90.a.a(v.a(w90.c.a(), w90.d.a(), this.j, this.k, this.l));
    }

    @Override // m90.u
    u90.d a() {
        return (u90.d) this.g.get();
    }

    @Override // m90.u
    t b() {
        return (t) this.m.get();
    }

    private e(Context context) {
        i(context);
    }
}
