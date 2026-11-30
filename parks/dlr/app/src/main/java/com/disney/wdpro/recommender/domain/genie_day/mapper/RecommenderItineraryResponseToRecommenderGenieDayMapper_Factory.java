package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData;
import com.disney.wdpro.recommender.domain.premier_pass_banner.mapper.RecommenderServiceToDomainLLPremierPassBannerMapper;
import com.disney.wdpro.recommender.domain.recommended_activities.mapper.RecommenderServiceToDomainRecommendedActivitiesMapper;
import com.disney.wdpro.recommender.services.model.ItineraryLightningLaneBannerDisplayResponse;
import com.disney.wdpro.recommender.services.model.V3Itinerary;
import com.disney.wdpro.recommender.services.model.reminder.RecommenderGeniePlusPurchaseReminderSectionResponse;
import java.util.List;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderItineraryResponseToRecommenderGenieDayMapper_Factory implements e<RecommenderItineraryResponseToRecommenderGenieDayMapper> {
    private final j<ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>>> recommenderServiceToDomainBundleBannerDisplayProvider;
    private final j<RecommenderServerToDomainDynamicDataMapper> recommenderServiceToDomainDynamicDataMapperProvider;
    private final j<RecommenderServiceToDomainItineraryAlertsMapper> recommenderServiceToDomainItineraryAlertsMapperProvider;
    private final j<RecommenderServiceToDomainLLPremierPassBannerMapper> recommenderServiceToDomainLLPremierPassBannerMapperProvider;
    private final j<RecommenderServiceToDomainRecommendedActivitiesMapper> recommenderServiceToDomainRecommendedActivitiesMapperProvider;
    private final j<ModelMapper<RecommenderGeniePlusPurchaseReminderSectionResponse, RecommenderGeniePlusPurchaseReminderSection>> serviceToDomainGpPurchaseReminderSectionMapperProvider;
    private final j<ModelMapper<V3Itinerary, RecommenderItinerary>> v3ItineraryToRecommenderItineraryMapperProvider;

    private RecommenderItineraryResponseToRecommenderGenieDayMapper_Factory(j<ModelMapper<V3Itinerary, RecommenderItinerary>> jVar, j<ModelMapper<RecommenderGeniePlusPurchaseReminderSectionResponse, RecommenderGeniePlusPurchaseReminderSection>> jVar2, j<RecommenderServerToDomainDynamicDataMapper> jVar3, j<RecommenderServiceToDomainRecommendedActivitiesMapper> jVar4, j<RecommenderServiceToDomainItineraryAlertsMapper> jVar5, j<ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>>> jVar6, j<RecommenderServiceToDomainLLPremierPassBannerMapper> jVar7) {
        this.v3ItineraryToRecommenderItineraryMapperProvider = jVar;
        this.serviceToDomainGpPurchaseReminderSectionMapperProvider = jVar2;
        this.recommenderServiceToDomainDynamicDataMapperProvider = jVar3;
        this.recommenderServiceToDomainRecommendedActivitiesMapperProvider = jVar4;
        this.recommenderServiceToDomainItineraryAlertsMapperProvider = jVar5;
        this.recommenderServiceToDomainBundleBannerDisplayProvider = jVar6;
        this.recommenderServiceToDomainLLPremierPassBannerMapperProvider = jVar7;
    }

    public static RecommenderItineraryResponseToRecommenderGenieDayMapper_Factory create(j<ModelMapper<V3Itinerary, RecommenderItinerary>> jVar, j<ModelMapper<RecommenderGeniePlusPurchaseReminderSectionResponse, RecommenderGeniePlusPurchaseReminderSection>> jVar2, j<RecommenderServerToDomainDynamicDataMapper> jVar3, j<RecommenderServiceToDomainRecommendedActivitiesMapper> jVar4, j<RecommenderServiceToDomainItineraryAlertsMapper> jVar5, j<ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>>> jVar6, j<RecommenderServiceToDomainLLPremierPassBannerMapper> jVar7) {
        return new RecommenderItineraryResponseToRecommenderGenieDayMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static RecommenderItineraryResponseToRecommenderGenieDayMapper newInstance(ModelMapper<V3Itinerary, RecommenderItinerary> modelMapper, ModelMapper<RecommenderGeniePlusPurchaseReminderSectionResponse, RecommenderGeniePlusPurchaseReminderSection> modelMapper2, RecommenderServerToDomainDynamicDataMapper recommenderServerToDomainDynamicDataMapper, RecommenderServiceToDomainRecommendedActivitiesMapper recommenderServiceToDomainRecommendedActivitiesMapper, RecommenderServiceToDomainItineraryAlertsMapper recommenderServiceToDomainItineraryAlertsMapper, ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>> modelMapper3, RecommenderServiceToDomainLLPremierPassBannerMapper recommenderServiceToDomainLLPremierPassBannerMapper) {
        return new RecommenderItineraryResponseToRecommenderGenieDayMapper(modelMapper, modelMapper2, recommenderServerToDomainDynamicDataMapper, recommenderServiceToDomainRecommendedActivitiesMapper, recommenderServiceToDomainItineraryAlertsMapper, modelMapper3, recommenderServiceToDomainLLPremierPassBannerMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderItineraryResponseToRecommenderGenieDayMapper m266get() {
        return newInstance((ModelMapper) this.v3ItineraryToRecommenderItineraryMapperProvider.get(), (ModelMapper) this.serviceToDomainGpPurchaseReminderSectionMapperProvider.get(), (RecommenderServerToDomainDynamicDataMapper) this.recommenderServiceToDomainDynamicDataMapperProvider.get(), (RecommenderServiceToDomainRecommendedActivitiesMapper) this.recommenderServiceToDomainRecommendedActivitiesMapperProvider.get(), (RecommenderServiceToDomainItineraryAlertsMapper) this.recommenderServiceToDomainItineraryAlertsMapperProvider.get(), (ModelMapper) this.recommenderServiceToDomainBundleBannerDisplayProvider.get(), (RecommenderServiceToDomainLLPremierPassBannerMapper) this.recommenderServiceToDomainLLPremierPassBannerMapperProvider.get());
    }
}
