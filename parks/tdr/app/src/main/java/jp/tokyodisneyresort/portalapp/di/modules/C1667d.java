package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationCtokenPremierAccessService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationCtokenPremierAccessServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1667d implements p015f7.d<AuthorizationCtokenPremierAccessService> {
    private final p042o7.b<Retrofit> a;

    public C1667d(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1667d a(p042o7.b<Retrofit> bVar) {
        return new C1667d(bVar);
    }

    public static AuthorizationCtokenPremierAccessService c(Retrofit retrofit) {
        return (AuthorizationCtokenPremierAccessService) p015f7.g.e(C1640a.a.c(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationCtokenPremierAccessService get() {
        return c(this.a.get());
    }
}
