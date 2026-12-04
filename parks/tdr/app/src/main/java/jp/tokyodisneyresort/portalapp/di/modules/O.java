package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.recommendfoods.RecommendFoodsService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideRecommendFoodsServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O implements p015f7.d<RecommendFoodsService> {
    private final p042o7.b<Retrofit> a;

    public O(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static O a(p042o7.b<Retrofit> bVar) {
        return new O(bVar);
    }

    public static RecommendFoodsService c(Retrofit retrofit) {
        return (RecommendFoodsService) p015f7.g.e(C1640a.a.N(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommendFoodsService get() {
        return c(this.a.get());
    }
}
