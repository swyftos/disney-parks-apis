package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.TpsTokenService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideTpsTokenServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z implements p015f7.d<TpsTokenService> {
    private final p042o7.b<Retrofit> a;

    public Z(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static Z a(p042o7.b<Retrofit> bVar) {
        return new Z(bVar);
    }

    public static TpsTokenService c(Retrofit retrofit) {
        return (TpsTokenService) p015f7.g.e(C1640a.a.X(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TpsTokenService get() {
        return c(this.a.get());
    }
}
