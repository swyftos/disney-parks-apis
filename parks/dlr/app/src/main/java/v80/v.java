package v80;

import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class v implements x80.b<t> {
    private final Provider<f90.a> a;
    private final Provider<f90.a> b;
    private final Provider<b90.e> c;
    private final Provider<c90.r> d;
    private final Provider<c90.v> e;

    public v(Provider<f90.a> provider, Provider<f90.a> provider2, Provider<b90.e> provider3, Provider<c90.r> provider4, Provider<c90.v> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static v a(Provider<f90.a> provider, Provider<f90.a> provider2, Provider<b90.e> provider3, Provider<c90.r> provider4, Provider<c90.v> provider5) {
        return new v(provider, provider2, provider3, provider4, provider5);
    }

    public static t c(f90.a aVar, f90.a aVar2, b90.e eVar, c90.r rVar, c90.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((f90.a) this.a.get(), (f90.a) this.b.get(), (b90.e) this.c.get(), (c90.r) this.d.get(), (c90.v) this.e.get());
    }
}
