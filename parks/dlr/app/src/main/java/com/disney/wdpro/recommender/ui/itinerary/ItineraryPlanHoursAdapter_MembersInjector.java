package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryPlanHoursAdapter_MembersInjector implements sk0.b<ItineraryPlanHoursAdapter> {
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryPlanHoursAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static sk0.b<ItineraryPlanHoursAdapter> create(tk0.j<RecommenderThemer> jVar) {
        return new ItineraryPlanHoursAdapter_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryPlanHoursAdapter itineraryPlanHoursAdapter, RecommenderThemer recommenderThemer) {
        itineraryPlanHoursAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryPlanHoursAdapter itineraryPlanHoursAdapter) {
        injectRecommenderThemer(itineraryPlanHoursAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
