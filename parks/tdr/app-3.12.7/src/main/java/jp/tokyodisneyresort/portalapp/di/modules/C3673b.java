package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AppVersionService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAppVersionServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3673b implements p022b7.d<AppVersionService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38108a;

    public C3673b(p139k7.b<Retrofit> bVar) {
        this.f38108a = bVar;
    }

    public static C3673b a(p139k7.b<Retrofit> bVar) {
        return new C3673b(bVar);
    }

    public static AppVersionService c(Retrofit retrofit) {
        return (AppVersionService) p022b7.g.e(C3664a.f38095a.a(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AppVersionService get() {
        return c(this.f38108a.get());
    }
}
