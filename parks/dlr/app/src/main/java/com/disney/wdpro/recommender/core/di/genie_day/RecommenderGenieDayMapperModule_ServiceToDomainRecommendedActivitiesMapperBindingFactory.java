package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRecommendedActivities;
import com.disney.wdpro.recommender.domain.recommended_activities.mapper.RecommenderServiceToDomainRecommendedActivitiesMapper;
import com.disney.wdpro.recommender.services.model.ItineraryRecommendedActivityResponse;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayMapperModule_ServiceToDomainRecommendedActivitiesMapperBindingFactory implements e<ModelMapper<List<ItineraryRecommendedActivityResponse>, List<RecommenderRecommendedActivities>>> {
    private final j<RecommenderServiceToDomainRecommendedActivitiesMapper> mapperProvider;
    private final RecommenderGenieDayMapperModule module;

    private RecommenderGenieDayMapperModule_ServiceToDomainRecommendedActivitiesMapperBindingFactory(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainRecommendedActivitiesMapper> jVar) {
        this.module = recommenderGenieDayMapperModule;
        this.mapperProvider = jVar;
    }

    public static RecommenderGenieDayMapperModule_ServiceToDomainRecommendedActivitiesMapperBindingFactory create(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainRecommendedActivitiesMapper> jVar) {
        return new RecommenderGenieDayMapperModule_ServiceToDomainRecommendedActivitiesMapperBindingFactory(recommenderGenieDayMapperModule, jVar);
    }

    public static ModelMapper<List<ItineraryRecommendedActivityResponse>, List<RecommenderRecommendedActivities>> serviceToDomainRecommendedActivitiesMapperBinding(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, RecommenderServiceToDomainRecommendedActivitiesMapper recommenderServiceToDomainRecommendedActivitiesMapper) {
        return (ModelMapper) i.e(recommenderGenieDayMapperModule.serviceToDomainRecommendedActivitiesMapperBinding(recommenderServiceToDomainRecommendedActivitiesMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<List<ItineraryRecommendedActivityResponse>, List<RecommenderRecommendedActivities>> m113get() {
        return serviceToDomainRecommendedActivitiesMapperBinding(this.module, (RecommenderServiceToDomainRecommendedActivitiesMapper) this.mapperProvider.get());
    }
}
