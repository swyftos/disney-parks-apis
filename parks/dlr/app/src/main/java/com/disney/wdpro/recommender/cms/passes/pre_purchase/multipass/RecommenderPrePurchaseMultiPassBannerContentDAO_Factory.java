package com.disney.wdpro.recommender.cms.passes.pre_purchase.multipass;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.passes.GeniePassData;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.RecommenderPrePurchaseBannerContent;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPrePurchaseMultiPassBannerContentDAO_Factory implements e<RecommenderPrePurchaseMultiPassBannerContentDAO> {
    private final j<ModelMapper<GeniePassData, RecommenderPrePurchaseBannerContent>> contentMapperProvider;
    private final j<w> databaseProvider;
    private final j<String> expContentIdProvider;
    private final j<Gson> gsonProvider;

    private RecommenderPrePurchaseMultiPassBannerContentDAO_Factory(j<w> jVar, j<String> jVar2, j<Gson> jVar3, j<ModelMapper<GeniePassData, RecommenderPrePurchaseBannerContent>> jVar4) {
        this.databaseProvider = jVar;
        this.expContentIdProvider = jVar2;
        this.gsonProvider = jVar3;
        this.contentMapperProvider = jVar4;
    }

    public static RecommenderPrePurchaseMultiPassBannerContentDAO_Factory create(j<w> jVar, j<String> jVar2, j<Gson> jVar3, j<ModelMapper<GeniePassData, RecommenderPrePurchaseBannerContent>> jVar4) {
        return new RecommenderPrePurchaseMultiPassBannerContentDAO_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderPrePurchaseMultiPassBannerContentDAO newInstance(w wVar, String str, Gson gson, ModelMapper<GeniePassData, RecommenderPrePurchaseBannerContent> modelMapper) {
        return new RecommenderPrePurchaseMultiPassBannerContentDAO(wVar, str, gson, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPrePurchaseMultiPassBannerContentDAO m29get() {
        return newInstance((w) this.databaseProvider.get(), (String) this.expContentIdProvider.get(), (Gson) this.gsonProvider.get(), (ModelMapper) this.contentMapperProvider.get());
    }
}
