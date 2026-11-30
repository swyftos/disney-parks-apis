package b90;

import c90.x;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class d implements x80.b<c> {
    private final Provider<Executor> a;
    private final Provider<w80.e> b;
    private final Provider<x> c;
    private final Provider<d90.d> d;
    private final Provider<e90.b> e;

    public d(Provider<Executor> provider, Provider<w80.e> provider2, Provider<x> provider3, Provider<d90.d> provider4, Provider<e90.b> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static d a(Provider<Executor> provider, Provider<w80.e> provider2, Provider<x> provider3, Provider<d90.d> provider4, Provider<e90.b> provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, w80.e eVar, x xVar, d90.d dVar, e90.b bVar) {
        return new c(executor, eVar, xVar, dVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.a.get(), (w80.e) this.b.get(), (x) this.c.get(), (d90.d) this.d.get(), (e90.b) this.e.get());
    }
}
