package com.disney.wdpro.recommender.cms.passes.post_purchase;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.passes.GeniePassData;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPostPurchaseMultiPassBannerContentDAO_Factory implements e<RecommenderPostPurchaseMultiPassBannerContentDAO> {
    private final j<ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent>> contentMapperProvider;
    private final j<w> databaseProvider;
    private final j<String> expContentIdProvider;
    private final j<Gson> gsonProvider;

    private RecommenderPostPurchaseMultiPassBannerContentDAO_Factory(j<w> jVar, j<String> jVar2, j<Gson> jVar3, j<ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent>> jVar4) {
        this.databaseProvider = jVar;
        this.expContentIdProvider = jVar2;
        this.gsonProvider = jVar3;
        this.contentMapperProvider = jVar4;
    }

    public static RecommenderPostPurchaseMultiPassBannerContentDAO_Factory create(j<w> jVar, j<String> jVar2, j<Gson> jVar3, j<ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent>> jVar4) {
        return new RecommenderPostPurchaseMultiPassBannerContentDAO_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderPostPurchaseMultiPassBannerContentDAO newInstance(w wVar, String str, Gson gson, ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent> modelMapper) {
        return new RecommenderPostPurchaseMultiPassBannerContentDAO(wVar, str, gson, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPostPurchaseMultiPassBannerContentDAO m23get() {
        return newInstance((w) this.databaseProvider.get(), (String) this.expContentIdProvider.get(), (Gson) this.gsonProvider.get(), (ModelMapper) this.contentMapperProvider.get());
    }
}
