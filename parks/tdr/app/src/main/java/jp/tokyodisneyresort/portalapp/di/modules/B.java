package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.FacilityService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideFacilityServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B implements p015f7.d<FacilityService> {
    private final p042o7.b<Retrofit> a;

    public B(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static B a(p042o7.b<Retrofit> bVar) {
        return new B(bVar);
    }

    public static FacilityService c(Retrofit retrofit) {
        return (FacilityService) p015f7.g.e(C1640a.a.A(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityService get() {
        return c(this.a.get());
    }
}
