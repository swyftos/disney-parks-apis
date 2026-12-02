package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.apis.StandbyPassAttractionService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideStandbyPassAttractionServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X implements p015f7.d<StandbyPassAttractionService> {
    private final p042o7.b<Retrofit> a;

    public X(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static X a(p042o7.b<Retrofit> bVar) {
        return new X(bVar);
    }

    public static StandbyPassAttractionService c(Retrofit retrofit) {
        return (StandbyPassAttractionService) p015f7.g.e(C1640a.a.V(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public StandbyPassAttractionService get() {
        return c(this.a.get());
    }
}
