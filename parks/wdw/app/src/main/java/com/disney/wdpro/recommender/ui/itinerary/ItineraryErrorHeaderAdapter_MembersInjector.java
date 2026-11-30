package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryErrorHeaderAdapter_MembersInjector implements im0.b<ItineraryErrorHeaderAdapter> {
    private final jm0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryErrorHeaderAdapter_MembersInjector(jm0.j<RecommenderThemer> jVar, jm0.j<ItineraryAnalytics> jVar2) {
        this.recommenderThemerProvider = jVar;
        this.itineraryAnalyticsProvider = jVar2;
    }

    public static im0.b<ItineraryErrorHeaderAdapter> create(jm0.j<RecommenderThemer> jVar, jm0.j<ItineraryAnalytics> jVar2) {
        return new ItineraryErrorHeaderAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectItineraryAnalytics(ItineraryErrorHeaderAdapter itineraryErrorHeaderAdapter, ItineraryAnalytics itineraryAnalytics) {
        itineraryErrorHeaderAdapter.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectRecommenderThemer(ItineraryErrorHeaderAdapter itineraryErrorHeaderAdapter, RecommenderThemer recommenderThemer) {
        itineraryErrorHeaderAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryErrorHeaderAdapter itineraryErrorHeaderAdapter) {
        injectRecommenderThemer(itineraryErrorHeaderAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectItineraryAnalytics(itineraryErrorHeaderAdapter, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
    }
}
