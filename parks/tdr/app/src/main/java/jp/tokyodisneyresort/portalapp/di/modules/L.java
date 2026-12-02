package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ParkInfoService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideParkInfoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L implements p015f7.d<ParkInfoService> {
    private final p042o7.b<Retrofit> a;

    public L(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static L a(p042o7.b<Retrofit> bVar) {
        return new L(bVar);
    }

    public static ParkInfoService c(Retrofit retrofit) {
        return (ParkInfoService) p015f7.g.e(C1640a.a.K(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ParkInfoService get() {
        return c(this.a.get());
    }
}
