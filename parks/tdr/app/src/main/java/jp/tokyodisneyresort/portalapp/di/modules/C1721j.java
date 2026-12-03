package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideClientAnalyticsServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1721j implements p015f7.d<ClientAnalyticsService> {
    private final p042o7.b<Retrofit> a;

    public C1721j(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1721j a(p042o7.b<Retrofit> bVar) {
        return new C1721j(bVar);
    }

    public static ClientAnalyticsService c(Retrofit retrofit) {
        return (ClientAnalyticsService) p015f7.g.e(C1640a.a.i(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ClientAnalyticsService get() {
        return c(this.a.get());
    }
}
