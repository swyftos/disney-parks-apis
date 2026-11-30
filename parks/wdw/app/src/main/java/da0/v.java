package da0;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes30.dex */
public final class v implements fa0.b<t> {
    private final Provider<na0.a> a;
    private final Provider<na0.a> b;
    private final Provider<ja0.e> c;
    private final Provider<ka0.r> d;
    private final Provider<ka0.v> e;

    public v(Provider<na0.a> provider, Provider<na0.a> provider2, Provider<ja0.e> provider3, Provider<ka0.r> provider4, Provider<ka0.v> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static v a(Provider<na0.a> provider, Provider<na0.a> provider2, Provider<ja0.e> provider3, Provider<ka0.r> provider4, Provider<ka0.v> provider5) {
        return new v(provider, provider2, provider3, provider4, provider5);
    }

    public static t c(na0.a aVar, na0.a aVar2, ja0.e eVar, ka0.r rVar, ka0.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((na0.a) this.a.get(), (na0.a) this.b.get(), (ja0.e) this.c.get(), (ka0.r) this.d.get(), (ka0.v) this.e.get());
    }
}
