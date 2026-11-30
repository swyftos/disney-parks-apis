package com.disney.wdpro.recommender.domain.home_banner;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderMultiPassHomeBannerRepositoryImpl_Factory implements e<RecommenderMultiPassHomeBannerRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData>> mapperProvider;
    private final j<RecommenderGenieVASServiceApi> recommenderGenieVASServiceApiProvider;

    private RecommenderMultiPassHomeBannerRepositoryImpl_Factory(j<RecommenderGenieVASServiceApi> jVar, j<o> jVar2, j<ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData>> jVar3) {
        this.recommenderGenieVASServiceApiProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapperProvider = jVar3;
    }

    public static RecommenderMultiPassHomeBannerRepositoryImpl_Factory create(j<RecommenderGenieVASServiceApi> jVar, j<o> jVar2, j<ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData>> jVar3) {
        return new RecommenderMultiPassHomeBannerRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderMultiPassHomeBannerRepositoryImpl newInstance(RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, o oVar, ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> modelMapper) {
        return new RecommenderMultiPassHomeBannerRepositoryImpl(recommenderGenieVASServiceApi, oVar, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMultiPassHomeBannerRepositoryImpl m286get() {
        return newInstance((RecommenderGenieVASServiceApi) this.recommenderGenieVASServiceApiProvider.get(), (o) this.crashHelperProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
