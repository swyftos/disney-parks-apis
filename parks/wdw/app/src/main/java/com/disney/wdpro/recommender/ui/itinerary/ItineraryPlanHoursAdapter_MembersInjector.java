package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryPlanHoursAdapter_MembersInjector implements im0.b<ItineraryPlanHoursAdapter> {
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryPlanHoursAdapter_MembersInjector(jm0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static im0.b<ItineraryPlanHoursAdapter> create(jm0.j<RecommenderThemer> jVar) {
        return new ItineraryPlanHoursAdapter_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryPlanHoursAdapter itineraryPlanHoursAdapter, RecommenderThemer recommenderThemer) {
        itineraryPlanHoursAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryPlanHoursAdapter itineraryPlanHoursAdapter) {
        injectRecommenderThemer(itineraryPlanHoursAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
