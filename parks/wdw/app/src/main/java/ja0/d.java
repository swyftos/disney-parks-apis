package ja0;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import ka0.x;

/* JADX INFO: loaded from: classes30.dex */
public final class d implements fa0.b<c> {
    private final Provider<Executor> a;
    private final Provider<ea0.e> b;
    private final Provider<x> c;
    private final Provider<la0.d> d;
    private final Provider<ma0.b> e;

    public d(Provider<Executor> provider, Provider<ea0.e> provider2, Provider<x> provider3, Provider<la0.d> provider4, Provider<ma0.b> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static d a(Provider<Executor> provider, Provider<ea0.e> provider2, Provider<x> provider3, Provider<la0.d> provider4, Provider<ma0.b> provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, ea0.e eVar, x xVar, la0.d dVar, ma0.b bVar) {
        return new c(executor, eVar, xVar, dVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.a.get(), (ea0.e) this.b.get(), (x) this.c.get(), (la0.d) this.d.get(), (ma0.b) this.e.get());
    }
}
