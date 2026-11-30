package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.mapper.RecommenderServiceToDomainLLBundleBannerMapper;
import com.disney.wdpro.recommender.services.model.ItineraryLightningLaneBannerDisplayResponse;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayMapperModule_ServiceToDomainLLBundleBannerMapperBindingFactory implements e<ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>>> {
    private final j<RecommenderServiceToDomainLLBundleBannerMapper> mapperProvider;
    private final RecommenderGenieDayMapperModule module;

    private RecommenderGenieDayMapperModule_ServiceToDomainLLBundleBannerMapperBindingFactory(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainLLBundleBannerMapper> jVar) {
        this.module = recommenderGenieDayMapperModule;
        this.mapperProvider = jVar;
    }

    public static RecommenderGenieDayMapperModule_ServiceToDomainLLBundleBannerMapperBindingFactory create(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainLLBundleBannerMapper> jVar) {
        return new RecommenderGenieDayMapperModule_ServiceToDomainLLBundleBannerMapperBindingFactory(recommenderGenieDayMapperModule, jVar);
    }

    public static ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>> serviceToDomainLLBundleBannerMapperBinding(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, RecommenderServiceToDomainLLBundleBannerMapper recommenderServiceToDomainLLBundleBannerMapper) {
        return (ModelMapper) i.e(recommenderGenieDayMapperModule.serviceToDomainLLBundleBannerMapperBinding(recommenderServiceToDomainLLBundleBannerMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>> m111get() {
        return serviceToDomainLLBundleBannerMapperBinding(this.module, (RecommenderServiceToDomainLLBundleBannerMapper) this.mapperProvider.get());
    }
}
