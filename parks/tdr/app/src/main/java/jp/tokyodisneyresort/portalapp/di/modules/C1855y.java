package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.EtagOnlinePhotoService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideEtagOnlinePhotoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1855y implements p015f7.d<EtagOnlinePhotoService> {
    private final p042o7.b<Retrofit> a;

    public C1855y(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1855y a(p042o7.b<Retrofit> bVar) {
        return new C1855y(bVar);
    }

    public static EtagOnlinePhotoService c(Retrofit retrofit) {
        return (EtagOnlinePhotoService) p015f7.g.e(C1640a.a.x(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EtagOnlinePhotoService get() {
        return c(this.a.get());
    }
}
