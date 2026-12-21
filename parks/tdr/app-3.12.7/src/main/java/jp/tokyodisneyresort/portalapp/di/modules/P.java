package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.recommendgoods.RecommendGoodsService;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideRecommendGoodsServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class P implements p022b7.d<RecommendGoodsService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Retrofit> f37957a;

    public P(p139k7.b<Retrofit> bVar) {
        this.f37957a = bVar;
    }

    public static P a(p139k7.b<Retrofit> bVar) {
        return new P(bVar);
    }

    public static RecommendGoodsService c(Retrofit retrofit) {
        return (RecommendGoodsService) p022b7.g.e(C3664a.f38095a.O(retrofit));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommendGoodsService get() {
        return c(this.f37957a.get());
    }
}
