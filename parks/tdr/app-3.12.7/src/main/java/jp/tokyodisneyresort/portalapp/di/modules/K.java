package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.OnlinePhotoService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideOnlinePhotoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K implements p022b7.d<OnlinePhotoService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37885a;

    public K(p139k7.b<Retrofit> bVar) {
        this.f37885a = bVar;
    }

    public static K a(p139k7.b<Retrofit> bVar) {
        return new K(bVar);
    }

    public static OnlinePhotoService c(Retrofit retrofit) {
        return (OnlinePhotoService) p022b7.g.e(C3664a.f38095a.J(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OnlinePhotoService get() {
        return c(this.f37885a.get());
    }
}
