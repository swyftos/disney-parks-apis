package c90;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class s implements x80.b<r> {
    private final Provider<Context> a;
    private final Provider<w80.e> b;
    private final Provider<d90.d> c;
    private final Provider<x> d;
    private final Provider<Executor> e;
    private final Provider<e90.b> f;
    private final Provider<f90.a> g;
    private final Provider<f90.a> h;
    private final Provider<d90.c> i;

    public s(Provider<Context> provider, Provider<w80.e> provider2, Provider<d90.d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<e90.b> provider6, Provider<f90.a> provider7, Provider<f90.a> provider8, Provider<d90.c> provider9) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
        this.f = provider6;
        this.g = provider7;
        this.h = provider8;
        this.i = provider9;
    }

    public static s a(Provider<Context> provider, Provider<w80.e> provider2, Provider<d90.d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<e90.b> provider6, Provider<f90.a> provider7, Provider<f90.a> provider8, Provider<d90.c> provider9) {
        return new s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static r c(Context context, w80.e eVar, d90.d dVar, x xVar, Executor executor, e90.b bVar, f90.a aVar, f90.a aVar2, d90.c cVar) {
        return new r(context, eVar, dVar, xVar, executor, bVar, aVar, aVar2, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.a.get(), (w80.e) this.b.get(), (d90.d) this.c.get(), (x) this.d.get(), (Executor) this.e.get(), (e90.b) this.f.get(), (f90.a) this.g.get(), (f90.a) this.h.get(), (d90.c) this.i.get());
    }
}
