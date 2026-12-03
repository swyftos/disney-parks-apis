package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.recommendgoods.RecommendGoodsService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideRecommendGoodsServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class P implements p015f7.d<RecommendGoodsService> {
    private final p042o7.b<Retrofit> a;

    public P(p042o7.b<Retrofit> bVar) {
        this.a = bVar;
    }

    public static P a(p042o7.b<Retrofit> bVar) {
        return new P(bVar);
    }

    public static RecommendGoodsService c(Retrofit retrofit) {
        return (RecommendGoodsService) p015f7.g.e(C1640a.a.O(retrofit));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommendGoodsService get() {
        return c(this.a.get());
    }
}
