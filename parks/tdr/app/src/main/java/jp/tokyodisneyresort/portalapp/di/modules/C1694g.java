package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationOnlineCheckInService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationOnlineCheckInServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1694g implements p015f7.d<AuthorizationOnlineCheckInService> {
    private final p042o7.b<Retrofit> a;

    public C1694g(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1694g a(p042o7.b<Retrofit> bVar) {
        return new C1694g(bVar);
    }

    public static AuthorizationOnlineCheckInService c(Retrofit retrofit) {
        return (AuthorizationOnlineCheckInService) p015f7.g.e(C1640a.a.f(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationOnlineCheckInService get() {
        return c(this.a.get());
    }
}
