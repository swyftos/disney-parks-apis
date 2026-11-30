package ka0;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes30.dex */
public final class s implements fa0.b<r> {
    private final Provider<Context> a;
    private final Provider<ea0.e> b;
    private final Provider<la0.d> c;
    private final Provider<x> d;
    private final Provider<Executor> e;
    private final Provider<ma0.b> f;
    private final Provider<na0.a> g;
    private final Provider<na0.a> h;
    private final Provider<la0.c> i;

    public s(Provider<Context> provider, Provider<ea0.e> provider2, Provider<la0.d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<ma0.b> provider6, Provider<na0.a> provider7, Provider<na0.a> provider8, Provider<la0.c> provider9) {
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

    public static s a(Provider<Context> provider, Provider<ea0.e> provider2, Provider<la0.d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<ma0.b> provider6, Provider<na0.a> provider7, Provider<na0.a> provider8, Provider<la0.c> provider9) {
        return new s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static r c(Context context, ea0.e eVar, la0.d dVar, x xVar, Executor executor, ma0.b bVar, na0.a aVar, na0.a aVar2, la0.c cVar) {
        return new r(context, eVar, dVar, xVar, executor, bVar, aVar, aVar2, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.a.get(), (ea0.e) this.b.get(), (la0.d) this.c.get(), (x) this.d.get(), (Executor) this.e.get(), (ma0.b) this.f.get(), (na0.a) this.g.get(), (na0.a) this.h.get(), (la0.c) this.i.get());
    }
}
