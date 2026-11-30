package s90;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import t90.x;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class d implements o90.b<c> {
    private final Provider<Executor> a;
    private final Provider<n90.e> b;
    private final Provider<x> c;
    private final Provider<u90.d> d;
    private final Provider<v90.b> e;

    public d(Provider<Executor> provider, Provider<n90.e> provider2, Provider<x> provider3, Provider<u90.d> provider4, Provider<v90.b> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static d a(Provider<Executor> provider, Provider<n90.e> provider2, Provider<x> provider3, Provider<u90.d> provider4, Provider<v90.b> provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, n90.e eVar, x xVar, u90.d dVar, v90.b bVar) {
        return new c(executor, eVar, xVar, dVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.a.get(), (n90.e) this.b.get(), (x) this.c.get(), (u90.d) this.d.get(), (v90.b) this.e.get());
    }
}
