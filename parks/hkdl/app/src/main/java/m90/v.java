package m90;

import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class v implements o90.b<t> {
    private final Provider<w90.a> a;
    private final Provider<w90.a> b;
    private final Provider<s90.e> c;
    private final Provider<t90.r> d;
    private final Provider<t90.v> e;

    public v(Provider<w90.a> provider, Provider<w90.a> provider2, Provider<s90.e> provider3, Provider<t90.r> provider4, Provider<t90.v> provider5) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.e = provider5;
    }

    public static v a(Provider<w90.a> provider, Provider<w90.a> provider2, Provider<s90.e> provider3, Provider<t90.r> provider4, Provider<t90.v> provider5) {
        return new v(provider, provider2, provider3, provider4, provider5);
    }

    public static t c(w90.a aVar, w90.a aVar2, s90.e eVar, t90.r rVar, t90.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((w90.a) this.a.get(), (w90.a) this.b.get(), (s90.e) this.c.get(), (t90.r) this.d.get(), (t90.v) this.e.get());
    }
}
