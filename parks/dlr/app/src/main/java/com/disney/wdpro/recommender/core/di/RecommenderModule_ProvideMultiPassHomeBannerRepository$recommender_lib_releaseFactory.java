package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepository;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideMultiPassHomeBannerRepository$recommender_lib_releaseFactory implements tk0.e<RecommenderMultiPassHomeBannerRepository> {
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData>> mapperProvider;
    private final RecommenderModule module;
    private final tk0.j<RecommenderGenieVASServiceApi> recommenderGenieVASServiceApiProvider;

    private RecommenderModule_ProvideMultiPassHomeBannerRepository$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<RecommenderGenieVASServiceApi> jVar, tk0.j<o> jVar2, tk0.j<ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData>> jVar3) {
        this.module = recommenderModule;
        this.recommenderGenieVASServiceApiProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapperProvider = jVar3;
    }

    public static RecommenderModule_ProvideMultiPassHomeBannerRepository$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<RecommenderGenieVASServiceApi> jVar, tk0.j<o> jVar2, tk0.j<ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData>> jVar3) {
        return new RecommenderModule_ProvideMultiPassHomeBannerRepository$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2, jVar3);
    }

    public static RecommenderMultiPassHomeBannerRepository provideMultiPassHomeBannerRepository$recommender_lib_release(RecommenderModule recommenderModule, RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, o oVar, ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> modelMapper) {
        return (RecommenderMultiPassHomeBannerRepository) tk0.i.e(recommenderModule.provideMultiPassHomeBannerRepository$recommender_lib_release(recommenderGenieVASServiceApi, oVar, modelMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMultiPassHomeBannerRepository m86get() {
        return provideMultiPassHomeBannerRepository$recommender_lib_release(this.module, (RecommenderGenieVASServiceApi) this.recommenderGenieVASServiceApiProvider.get(), (o) this.crashHelperProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
