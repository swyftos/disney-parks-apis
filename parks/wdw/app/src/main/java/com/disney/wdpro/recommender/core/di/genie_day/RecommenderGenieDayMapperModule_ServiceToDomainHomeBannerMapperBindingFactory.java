package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.home_banner.mapper.RecommenderServiceToDomainHomeBannerMapper;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderGenieDayMapperModule_ServiceToDomainHomeBannerMapperBindingFactory implements e<ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData>> {
    private final j<RecommenderServiceToDomainHomeBannerMapper> mapperProvider;
    private final RecommenderGenieDayMapperModule module;

    private RecommenderGenieDayMapperModule_ServiceToDomainHomeBannerMapperBindingFactory(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainHomeBannerMapper> jVar) {
        this.module = recommenderGenieDayMapperModule;
        this.mapperProvider = jVar;
    }

    public static RecommenderGenieDayMapperModule_ServiceToDomainHomeBannerMapperBindingFactory create(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainHomeBannerMapper> jVar) {
        return new RecommenderGenieDayMapperModule_ServiceToDomainHomeBannerMapperBindingFactory(recommenderGenieDayMapperModule, jVar);
    }

    public static ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> serviceToDomainHomeBannerMapperBinding(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, RecommenderServiceToDomainHomeBannerMapper recommenderServiceToDomainHomeBannerMapper) {
        return (ModelMapper) i.e(recommenderGenieDayMapperModule.serviceToDomainHomeBannerMapperBinding(recommenderServiceToDomainHomeBannerMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> m109get() {
        return serviceToDomainHomeBannerMapperBinding(this.module, (RecommenderServiceToDomainHomeBannerMapper) this.mapperProvider.get());
    }
}
