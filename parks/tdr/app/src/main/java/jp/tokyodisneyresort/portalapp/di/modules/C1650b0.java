package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.UserService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideUserServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1650b0 implements p015f7.d<UserService> {
    private final p042o7.b<Retrofit> a;

    public C1650b0(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1650b0 a(p042o7.b<Retrofit> bVar) {
        return new C1650b0(bVar);
    }

    public static UserService c(Retrofit retrofit) {
        return (UserService) p015f7.g.e(C1640a.a.Z(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserService get() {
        return c(this.a.get());
    }
}
