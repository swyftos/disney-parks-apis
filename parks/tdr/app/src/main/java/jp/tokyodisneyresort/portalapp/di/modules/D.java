package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.GuestsService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideGuestsServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class D implements p015f7.d<GuestsService> {
    private final p042o7.b<Retrofit> a;

    public D(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static D a(p042o7.b<Retrofit> bVar) {
        return new D(bVar);
    }

    public static GuestsService c(Retrofit retrofit) {
        return (GuestsService) p015f7.g.e(C1640a.a.C(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GuestsService get() {
        return c(this.a.get());
    }
}
