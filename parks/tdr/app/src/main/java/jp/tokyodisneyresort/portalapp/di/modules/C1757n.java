package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenOnlinePhotoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1757n implements p015f7.d<CtokenOnlinePhotoService> {
    private final p042o7.b<Retrofit> a;

    public C1757n(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1757n a(p042o7.b<Retrofit> bVar) {
        return new C1757n(bVar);
    }

    public static CtokenOnlinePhotoService c(Retrofit retrofit) {
        return (CtokenOnlinePhotoService) p015f7.g.e(C1640a.a.m(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenOnlinePhotoService get() {
        return c(this.a.get());
    }
}
