package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.SimpleService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideSimpleServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class V implements p015f7.d<SimpleService> {
    private final p042o7.b<Retrofit> a;

    public V(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static V a(p042o7.b<Retrofit> bVar) {
        return new V(bVar);
    }

    public static SimpleService c(Retrofit retrofit) {
        return (SimpleService) p015f7.g.e(C1640a.a.T(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SimpleService get() {
        return c(this.a.get());
    }
}
