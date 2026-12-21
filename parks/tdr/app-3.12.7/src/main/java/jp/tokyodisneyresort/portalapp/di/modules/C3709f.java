package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationLoginService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideAuthorizationLoginServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3709f implements p022b7.d<AuthorizationLoginService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f38151a;

    public C3709f(p139k7.b<Retrofit> bVar) {
        this.f38151a = bVar;
    }

    public static C3709f a(p139k7.b<Retrofit> bVar) {
        return new C3709f(bVar);
    }

    public static AuthorizationLoginService c(Retrofit retrofit) {
        return (AuthorizationLoginService) p022b7.g.e(C3664a.f38095a.e(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthorizationLoginService get() {
        return c(this.f38151a.get());
    }
}
