package com.disney.wdpro.recommender.cms.passes.post_purchase.premier;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.passes.GeniePassData;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseBannerContent;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPostPurchasePremierBannerContentDAO_Factory implements e<RecommenderPostPurchasePremierBannerContentDAO> {
    private final j<ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent>> contentMapperProvider;
    private final j<w> databaseProvider;
    private final j<String> expContentIdProvider;
    private final j<Gson> gsonProvider;

    private RecommenderPostPurchasePremierBannerContentDAO_Factory(j<w> jVar, j<String> jVar2, j<Gson> jVar3, j<ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent>> jVar4) {
        this.databaseProvider = jVar;
        this.expContentIdProvider = jVar2;
        this.gsonProvider = jVar3;
        this.contentMapperProvider = jVar4;
    }

    public static RecommenderPostPurchasePremierBannerContentDAO_Factory create(j<w> jVar, j<String> jVar2, j<Gson> jVar3, j<ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent>> jVar4) {
        return new RecommenderPostPurchasePremierBannerContentDAO_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderPostPurchasePremierBannerContentDAO newInstance(w wVar, String str, Gson gson, ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent> modelMapper) {
        return new RecommenderPostPurchasePremierBannerContentDAO(wVar, str, gson, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPostPurchasePremierBannerContentDAO m26get() {
        return newInstance((w) this.databaseProvider.get(), (String) this.expContentIdProvider.get(), (Gson) this.gsonProvider.get(), (ModelMapper) this.contentMapperProvider.get());
    }
}
