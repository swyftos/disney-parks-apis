package t90;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class s implements o90.b<r> {
    private final Provider<Context> a;
    private final Provider<n90.e> b;
    private final Provider<u90.d> c;
    private final Provider<x> d;
    private final Provider<Executor> e;
    private final Provider<v90.b> f;
    private final Provider<w90.a> g;
    private final Provider<w90.a> h;
    private final Provider<u90.c> i;

    public s(Provider<Context> provider, Provider<n90.e> provider2, Provider<u90.d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<v90.b> provider6, Provider<w90.a> provider7, Provider<w90.a> provider8, Provider<u90.c> provider9) {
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

    public static s a(Provider<Context> provider, Provider<n90.e> provider2, Provider<u90.d> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<v90.b> provider6, Provider<w90.a> provider7, Provider<w90.a> provider8, Provider<u90.c> provider9) {
        return new s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static r c(Context context, n90.e eVar, u90.d dVar, x xVar, Executor executor, v90.b bVar, w90.a aVar, w90.a aVar2, u90.c cVar) {
        return new r(context, eVar, dVar, xVar, executor, bVar, aVar, aVar2, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.a.get(), (n90.e) this.b.get(), (u90.d) this.c.get(), (x) this.d.get(), (Executor) this.e.get(), (v90.b) this.f.get(), (w90.a) this.g.get(), (w90.a) this.h.get(), (u90.c) this.i.get());
    }
}
