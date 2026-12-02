package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ETagFacilityService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideETagFacilityServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1828v implements p015f7.d<ETagFacilityService> {
    private final p042o7.b<Retrofit> a;

    public C1828v(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1828v a(p042o7.b<Retrofit> bVar) {
        return new C1828v(bVar);
    }

    public static ETagFacilityService c(Retrofit retrofit) {
        return (ETagFacilityService) p015f7.g.e(C1640a.a.u(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ETagFacilityService get() {
        return c(this.a.get());
    }
}
