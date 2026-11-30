package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderMyDayStateFactory_Factory implements e<RecommenderMyDayStateFactory> {
    private final j<DestinationCode> destinationCodeProvider;
    private final j<RecommenderGeniePlusStateFactory> recommenderGeniePlusStateFactoryProvider;
    private final j<RecommenderItineraryItemFactory> recommenderItineraryItemFactoryProvider;
    private final j<RecommenderItinerarySummaryParkStateFactory> recommenderItinerarySummaryParkStateFactoryProvider;
    private final j<RecommenderMyDayBundleBannerStateFactory> recommenderMyDayBundleBannerStateFactoryProvider;
    private final j<RecommenderMyDayPremierBannerStateFactory> recommenderMyDayPremierBannerStateFactoryProvider;
    private final j<RecommenderMyDayRecommendedActivitiesStateFactory> recommenderMyDayRecommendedActivitiesStateFactoryProvider;
    private final j<RecommenderMyDayReminderStateFactory> recommenderMyDayReminderStateFactoryProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private RecommenderMyDayStateFactory_Factory(j<RecommenderMyDayReminderStateFactory> jVar, j<RecommenderMyDayRecommendedActivitiesStateFactory> jVar2, j<RecommenderItinerarySummaryParkStateFactory> jVar3, j<RecommenderGeniePlusStateFactory> jVar4, j<RecommenderItineraryItemFactory> jVar5, j<RecommenderMyDayBundleBannerStateFactory> jVar6, j<RecommenderMyDayPremierBannerStateFactory> jVar7, j<RecommenderThemer> jVar8, j<DestinationCode> jVar9) {
        this.recommenderMyDayReminderStateFactoryProvider = jVar;
        this.recommenderMyDayRecommendedActivitiesStateFactoryProvider = jVar2;
        this.recommenderItinerarySummaryParkStateFactoryProvider = jVar3;
        this.recommenderGeniePlusStateFactoryProvider = jVar4;
        this.recommenderItineraryItemFactoryProvider = jVar5;
        this.recommenderMyDayBundleBannerStateFactoryProvider = jVar6;
        this.recommenderMyDayPremierBannerStateFactoryProvider = jVar7;
        this.recommenderThemerProvider = jVar8;
        this.destinationCodeProvider = jVar9;
    }

    public static RecommenderMyDayStateFactory_Factory create(j<RecommenderMyDayReminderStateFactory> jVar, j<RecommenderMyDayRecommendedActivitiesStateFactory> jVar2, j<RecommenderItinerarySummaryParkStateFactory> jVar3, j<RecommenderGeniePlusStateFactory> jVar4, j<RecommenderItineraryItemFactory> jVar5, j<RecommenderMyDayBundleBannerStateFactory> jVar6, j<RecommenderMyDayPremierBannerStateFactory> jVar7, j<RecommenderThemer> jVar8, j<DestinationCode> jVar9) {
        return new RecommenderMyDayStateFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static RecommenderMyDayStateFactory newInstance(RecommenderMyDayReminderStateFactory recommenderMyDayReminderStateFactory, RecommenderMyDayRecommendedActivitiesStateFactory recommenderMyDayRecommendedActivitiesStateFactory, RecommenderItinerarySummaryParkStateFactory recommenderItinerarySummaryParkStateFactory, RecommenderGeniePlusStateFactory recommenderGeniePlusStateFactory, RecommenderItineraryItemFactory recommenderItineraryItemFactory, RecommenderMyDayBundleBannerStateFactory recommenderMyDayBundleBannerStateFactory, RecommenderMyDayPremierBannerStateFactory recommenderMyDayPremierBannerStateFactory, RecommenderThemer recommenderThemer, DestinationCode destinationCode) {
        return new RecommenderMyDayStateFactory(recommenderMyDayReminderStateFactory, recommenderMyDayRecommendedActivitiesStateFactory, recommenderItinerarySummaryParkStateFactory, recommenderGeniePlusStateFactory, recommenderItineraryItemFactory, recommenderMyDayBundleBannerStateFactory, recommenderMyDayPremierBannerStateFactory, recommenderThemer, destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMyDayStateFactory m61get() {
        return newInstance((RecommenderMyDayReminderStateFactory) this.recommenderMyDayReminderStateFactoryProvider.get(), (RecommenderMyDayRecommendedActivitiesStateFactory) this.recommenderMyDayRecommendedActivitiesStateFactoryProvider.get(), (RecommenderItinerarySummaryParkStateFactory) this.recommenderItinerarySummaryParkStateFactoryProvider.get(), (RecommenderGeniePlusStateFactory) this.recommenderGeniePlusStateFactoryProvider.get(), (RecommenderItineraryItemFactory) this.recommenderItineraryItemFactoryProvider.get(), (RecommenderMyDayBundleBannerStateFactory) this.recommenderMyDayBundleBannerStateFactoryProvider.get(), (RecommenderMyDayPremierBannerStateFactory) this.recommenderMyDayPremierBannerStateFactoryProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (DestinationCode) this.destinationCodeProvider.get());
    }
}
