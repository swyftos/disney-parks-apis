package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.LoginService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideLoginServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F implements p015f7.d<LoginService> {
    private final p042o7.b<Retrofit> a;

    public F(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static F a(p042o7.b<Retrofit> bVar) {
        return new F(bVar);
    }

    public static LoginService c(Retrofit retrofit) {
        return (LoginService) p015f7.g.e(C1640a.a.E(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginService get() {
        return c(this.a.get());
    }
}
