package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationLoginService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationLoginServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1685f implements p015f7.d<AuthorizationLoginService> {
    private final p042o7.b<Retrofit> a;

    public C1685f(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1685f a(p042o7.b<Retrofit> bVar) {
        return new C1685f(bVar);
    }

    public static AuthorizationLoginService c(Retrofit retrofit) {
        return (AuthorizationLoginService) p015f7.g.e(C1640a.a.e(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationLoginService get() {
        return c(this.a.get());
    }
}
