package la0;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes30.dex */
public final class n0 implements fa0.b<m0> {
    private final Provider<na0.a> a;
    private final Provider<na0.a> b;
    private final Provider<e> c;
    private final Provider<t0> d;
    private final Provider<String> e;

    public n0(Provider<na0.a> provider, Provider<na0.a> provider2, Provider<e> provider3, Provider<t0> provider4, Provider<String> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static n0 a(Provider<na0.a> provider, Provider<na0.a> provider2, Provider<e> provider3, Provider<t0> provider4, Provider<String> provider5) {
        return new n0(provider, provider2, provider3, provider4, provider5);
    }

    public static m0 c(na0.a aVar, na0.a aVar2, Object obj, Object obj2, Provider<String> provider) {
        return new m0(aVar, aVar2, (e) obj, (t0) obj2, provider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m0 get() {
        return c((na0.a) this.a.get(), (na0.a) this.b.get(), this.c.get(), this.d.get(), this.e);
    }
}
