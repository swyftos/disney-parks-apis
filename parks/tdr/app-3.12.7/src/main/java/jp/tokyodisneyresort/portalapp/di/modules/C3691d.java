package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationCtokenPremierAccessService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationCtokenPremierAccessServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3691d implements p022b7.d<AuthorizationCtokenPremierAccessService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38130a;

    public C3691d(p139k7.b<Retrofit> bVar) {
        this.f38130a = bVar;
    }

    public static C3691d a(p139k7.b<Retrofit> bVar) {
        return new C3691d(bVar);
    }

    public static AuthorizationCtokenPremierAccessService c(Retrofit retrofit) {
        return (AuthorizationCtokenPremierAccessService) p022b7.g.e(C3664a.f38095a.c(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationCtokenPremierAccessService get() {
        return c(this.f38130a.get());
    }
}
