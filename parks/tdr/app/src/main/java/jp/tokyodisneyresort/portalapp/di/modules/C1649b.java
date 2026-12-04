package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AppVersionService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAppVersionServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1649b implements p015f7.d<AppVersionService> {
    private final p042o7.b<Retrofit> a;

    public C1649b(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1649b a(p042o7.b<Retrofit> bVar) {
        return new C1649b(bVar);
    }

    public static AppVersionService c(Retrofit retrofit) {
        return (AppVersionService) p015f7.g.e(C1640a.a.a(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AppVersionService get() {
        return c(this.a.get());
    }
}
