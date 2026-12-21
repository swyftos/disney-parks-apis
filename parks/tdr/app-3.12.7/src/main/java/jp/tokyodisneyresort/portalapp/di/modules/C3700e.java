package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationExperienceShareService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationExperienceShareServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3700e implements p022b7.d<AuthorizationExperienceShareService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38141a;

    public C3700e(p139k7.b<Retrofit> bVar) {
        this.f38141a = bVar;
    }

    public static C3700e a(p139k7.b<Retrofit> bVar) {
        return new C3700e(bVar);
    }

    public static AuthorizationExperienceShareService c(Retrofit retrofit) {
        return (AuthorizationExperienceShareService) p022b7.g.e(C3664a.f38095a.d(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationExperienceShareService get() {
        return c(this.f38141a.get());
    }
}
