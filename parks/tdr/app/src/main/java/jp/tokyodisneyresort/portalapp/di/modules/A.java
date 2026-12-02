package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.FacilitiesService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideFacilitiesServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A implements p015f7.d<FacilitiesService> {
    private final p042o7.b<Retrofit> a;

    public A(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static A a(p042o7.b<Retrofit> bVar) {
        return new A(bVar);
    }

    public static FacilitiesService c(Retrofit retrofit) {
        return (FacilitiesService) p015f7.g.e(C1640a.a.z(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilitiesService get() {
        return c(this.a.get());
    }
}
