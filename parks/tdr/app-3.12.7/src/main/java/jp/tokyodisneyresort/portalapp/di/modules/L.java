package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.ParkInfoService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideParkInfoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class L implements p022b7.d<ParkInfoService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37898a;

    public L(p139k7.b<Retrofit> bVar) {
        this.f37898a = bVar;
    }

    public static L a(p139k7.b<Retrofit> bVar) {
        return new L(bVar);
    }

    public static ParkInfoService c(Retrofit retrofit) {
        return (ParkInfoService) p022b7.g.e(C3664a.f38095a.K(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ParkInfoService get() {
        return c(this.f37898a.get());
    }
}
