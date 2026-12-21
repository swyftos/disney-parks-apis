package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideClientAnalyticsServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3745j implements p022b7.d<ClientAnalyticsService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38185a;

    public C3745j(p139k7.b<Retrofit> bVar) {
        this.f38185a = bVar;
    }

    public static C3745j a(p139k7.b<Retrofit> bVar) {
        return new C3745j(bVar);
    }

    public static ClientAnalyticsService c(Retrofit retrofit) {
        return (ClientAnalyticsService) p022b7.g.e(C3664a.f38095a.i(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ClientAnalyticsService get() {
        return c(this.f38185a.get());
    }
}
