package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.OnlinePhotoService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideOnlinePhotoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K implements p015f7.d<OnlinePhotoService> {
    private final p042o7.b<Retrofit> a;

    public K(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static K a(p042o7.b<Retrofit> bVar) {
        return new K(bVar);
    }

    public static OnlinePhotoService c(Retrofit retrofit) {
        return (OnlinePhotoService) p015f7.g.e(C1640a.a.J(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OnlinePhotoService get() {
        return c(this.a.get());
    }
}
