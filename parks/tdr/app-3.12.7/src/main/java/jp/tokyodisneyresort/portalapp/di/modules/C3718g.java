package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationOnlineCheckInService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationOnlineCheckInServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3718g implements p022b7.d<AuthorizationOnlineCheckInService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38160a;

    public C3718g(p139k7.b<Retrofit> bVar) {
        this.f38160a = bVar;
    }

    public static C3718g a(p139k7.b<Retrofit> bVar) {
        return new C3718g(bVar);
    }

    public static AuthorizationOnlineCheckInService c(Retrofit retrofit) {
        return (AuthorizationOnlineCheckInService) p022b7.g.e(C3664a.f38095a.f(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationOnlineCheckInService get() {
        return c(this.f38160a.get());
    }
}
