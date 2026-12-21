package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideCtokenOnlinePhotoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3781n implements p022b7.d<CtokenOnlinePhotoService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38213a;

    public C3781n(p139k7.b<Retrofit> bVar) {
        this.f38213a = bVar;
    }

    public static C3781n a(p139k7.b<Retrofit> bVar) {
        return new C3781n(bVar);
    }

    public static CtokenOnlinePhotoService c(Retrofit retrofit) {
        return (CtokenOnlinePhotoService) p022b7.g.e(C3664a.f38095a.m(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenOnlinePhotoService get() {
        return c(this.f38213a.get());
    }
}
