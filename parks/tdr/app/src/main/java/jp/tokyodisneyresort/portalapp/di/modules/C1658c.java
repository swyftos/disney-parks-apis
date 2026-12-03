package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ApplicationService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideApplicationServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1658c implements p015f7.d<ApplicationService> {
    private final p042o7.b<Retrofit> a;

    public C1658c(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1658c a(p042o7.b<Retrofit> bVar) {
        return new C1658c(bVar);
    }

    public static ApplicationService c(Retrofit retrofit) {
        return (ApplicationService) p015f7.g.e(C1640a.a.b(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ApplicationService get() {
        return c(this.a.get());
    }
}
