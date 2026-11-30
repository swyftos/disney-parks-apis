package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderServiceToDomainItineraryAlertsMapper;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderItineraryAlertIndicator;
import com.disney.wdpro.recommender.services.model.ItineraryAlertIndicator;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayMapperModule_ServiceToDomainItineraryAlertsMapperBindingFactory implements e<ModelMapper<List<ItineraryAlertIndicator>, List<RecommenderItineraryAlertIndicator>>> {
    private final j<RecommenderServiceToDomainItineraryAlertsMapper> mapperProvider;
    private final RecommenderGenieDayMapperModule module;

    private RecommenderGenieDayMapperModule_ServiceToDomainItineraryAlertsMapperBindingFactory(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainItineraryAlertsMapper> jVar) {
        this.module = recommenderGenieDayMapperModule;
        this.mapperProvider = jVar;
    }

    public static RecommenderGenieDayMapperModule_ServiceToDomainItineraryAlertsMapperBindingFactory create(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderServiceToDomainItineraryAlertsMapper> jVar) {
        return new RecommenderGenieDayMapperModule_ServiceToDomainItineraryAlertsMapperBindingFactory(recommenderGenieDayMapperModule, jVar);
    }

    public static ModelMapper<List<ItineraryAlertIndicator>, List<RecommenderItineraryAlertIndicator>> serviceToDomainItineraryAlertsMapperBinding(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, RecommenderServiceToDomainItineraryAlertsMapper recommenderServiceToDomainItineraryAlertsMapper) {
        return (ModelMapper) i.e(recommenderGenieDayMapperModule.serviceToDomainItineraryAlertsMapperBinding(recommenderServiceToDomainItineraryAlertsMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<List<ItineraryAlertIndicator>, List<RecommenderItineraryAlertIndicator>> m110get() {
        return serviceToDomainItineraryAlertsMapperBinding(this.module, (RecommenderServiceToDomainItineraryAlertsMapper) this.mapperProvider.get());
    }
}
