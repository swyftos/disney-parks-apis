package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.CtokenEntryRequestFacilitiesService;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiModule_ProvideEntryRequestsServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1846x implements p015f7.d<CtokenEntryRequestFacilitiesService> {
    private final p042o7.b<Retrofit> a;

    public C1846x(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static C1846x a(p042o7.b<Retrofit> bVar) {
        return new C1846x(bVar);
    }

    public static CtokenEntryRequestFacilitiesService c(Retrofit retrofit) {
        return (CtokenEntryRequestFacilitiesService) p015f7.g.e(C1640a.a.w(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CtokenEntryRequestFacilitiesService get() {
        return c(this.a.get());
    }
}
