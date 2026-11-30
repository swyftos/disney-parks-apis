package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.premier_pass_banner.RecommenderPremierPassBannerDisplayData;
import com.disney.wdpro.recommender.domain.premier_pass_banner.mapper.RecommenderServiceToDomainLLPremierPassBannerMapper;
import com.disney.wdpro.recommender.services.model.PremierPassBannerResponse;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayMapperModule_ServiceToDomainLLPremierBannerMapperBindingFactory implements e<ModelMapper<List<PremierPassBannerResponse>, List<RecommenderPremierPassBannerDisplayData>>> {
    private final j<RecommenderServiceToDomainLLPremierPassBannerMapper> mapperProvider;
    private final RecommenderGenieDayMapperModule module;

    private RecommenderGenieDayMapperModule_ServiceToDomainLLPremierBannerMapperBindingFactory(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainLLPremierPassBannerMapper> jVar) {
        this.module = recommenderGenieDayMapperModule;
        this.mapperProvider = jVar;
    }

    public static RecommenderGenieDayMapperModule_ServiceToDomainLLPremierBannerMapperBindingFactory create(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainLLPremierPassBannerMapper> jVar) {
        return new RecommenderGenieDayMapperModule_ServiceToDomainLLPremierBannerMapperBindingFactory(recommenderGenieDayMapperModule, jVar);
    }

    public static ModelMapper<List<PremierPassBannerResponse>, List<RecommenderPremierPassBannerDisplayData>> serviceToDomainLLPremierBannerMapperBinding(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, RecommenderServiceToDomainLLPremierPassBannerMapper recommenderServiceToDomainLLPremierPassBannerMapper) {
        return (ModelMapper) i.e(recommenderGenieDayMapperModule.serviceToDomainLLPremierBannerMapperBinding(recommenderServiceToDomainLLPremierPassBannerMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<List<PremierPassBannerResponse>, List<RecommenderPremierPassBannerDisplayData>> m112get() {
        return serviceToDomainLLPremierBannerMapperBinding(this.module, (RecommenderServiceToDomainLLPremierPassBannerMapper) this.mapperProvider.get());
    }
}
