package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationExperienceShareService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationExperienceShareServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1676e implements p015f7.d<AuthorizationExperienceShareService> {
    private final p042o7.b<Retrofit> a;

    public C1676e(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1676e a(p042o7.b<Retrofit> bVar) {
        return new C1676e(bVar);
    }

    public static AuthorizationExperienceShareService c(Retrofit retrofit) {
        return (AuthorizationExperienceShareService) p015f7.g.e(C1640a.a.d(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationExperienceShareService get() {
        return c(this.a.get());
    }
}
