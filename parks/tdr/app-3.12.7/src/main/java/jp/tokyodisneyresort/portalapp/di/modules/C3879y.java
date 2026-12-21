package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.EtagOnlinePhotoService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideEtagOnlinePhotoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3879y implements p022b7.d<EtagOnlinePhotoService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38370a;

    public C3879y(p139k7.b<Retrofit> bVar) {
        this.f38370a = bVar;
    }

    public static C3879y a(p139k7.b<Retrofit> bVar) {
        return new C3879y(bVar);
    }

    public static EtagOnlinePhotoService c(Retrofit retrofit) {
        return (EtagOnlinePhotoService) p022b7.g.e(C3664a.f38095a.x(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EtagOnlinePhotoService get() {
        return c(this.f38370a.get());
    }
}
