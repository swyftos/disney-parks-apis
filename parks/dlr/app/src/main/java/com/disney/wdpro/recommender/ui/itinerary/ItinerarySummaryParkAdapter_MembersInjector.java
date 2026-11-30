package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItinerarySummaryParkAdapter_MembersInjector implements sk0.b<ItinerarySummaryParkAdapter> {
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<x> timeProvider;

    private ItinerarySummaryParkAdapter_MembersInjector(tk0.j<PicassoUtils> jVar, tk0.j<RecommenderThemer> jVar2, tk0.j<FacilityManager> jVar3, tk0.j<ItineraryAnalytics> jVar4, tk0.j<DestinationCode> jVar5, tk0.j<x> jVar6) {
        this.picassoUtilsProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.facilityManagerProvider = jVar3;
        this.itineraryAnalyticsProvider = jVar4;
        this.destinationCodeProvider = jVar5;
        this.timeProvider = jVar6;
    }

    public static sk0.b<ItinerarySummaryParkAdapter> create(tk0.j<PicassoUtils> jVar, tk0.j<RecommenderThemer> jVar2, tk0.j<FacilityManager> jVar3, tk0.j<ItineraryAnalytics> jVar4, tk0.j<DestinationCode> jVar5, tk0.j<x> jVar6) {
        return new ItinerarySummaryParkAdapter_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectDestinationCode(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, DestinationCode destinationCode) {
        itinerarySummaryParkAdapter.destinationCode = destinationCode;
    }

    public static void injectFacilityManager(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, FacilityManager facilityManager) {
        itinerarySummaryParkAdapter.facilityManager = facilityManager;
    }

    public static void injectItineraryAnalytics(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, ItineraryAnalytics itineraryAnalytics) {
        itinerarySummaryParkAdapter.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectPicassoUtils(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, PicassoUtils picassoUtils) {
        itinerarySummaryParkAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, RecommenderThemer recommenderThemer) {
        itinerarySummaryParkAdapter.recommenderThemer = recommenderThemer;
    }

    public static void injectTime(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter, x xVar) {
        itinerarySummaryParkAdapter.time = xVar;
    }

    public void injectMembers(ItinerarySummaryParkAdapter itinerarySummaryParkAdapter) {
        injectPicassoUtils(itinerarySummaryParkAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectRecommenderThemer(itinerarySummaryParkAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectFacilityManager(itinerarySummaryParkAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectItineraryAnalytics(itinerarySummaryParkAdapter, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
        injectDestinationCode(itinerarySummaryParkAdapter, (DestinationCode) this.destinationCodeProvider.get());
        injectTime(itinerarySummaryParkAdapter, (x) this.timeProvider.get());
    }
}
