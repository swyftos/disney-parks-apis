package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.spotlight.SpotlightService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideSpotlightServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W implements p015f7.d<SpotlightService> {
    private final p042o7.b<Retrofit> a;

    public W(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static W a(p042o7.b<Retrofit> bVar) {
        return new W(bVar);
    }

    public static SpotlightService c(Retrofit retrofit) {
        return (SpotlightService) p015f7.g.e(C1640a.a.U(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SpotlightService get() {
        return c(this.a.get());
    }
}
