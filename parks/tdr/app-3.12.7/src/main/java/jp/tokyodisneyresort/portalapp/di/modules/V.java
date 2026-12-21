package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.SimpleService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideSimpleServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V implements p022b7.d<SimpleService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38022a;

    public V(p139k7.b<Retrofit> bVar) {
        this.f38022a = bVar;
    }

    public static V a(p139k7.b<Retrofit> bVar) {
        return new V(bVar);
    }

    public static SimpleService c(Retrofit retrofit) {
        return (SimpleService) p022b7.g.e(C3664a.f38095a.T(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SimpleService get() {
        return c(this.f38022a.get());
    }
}
