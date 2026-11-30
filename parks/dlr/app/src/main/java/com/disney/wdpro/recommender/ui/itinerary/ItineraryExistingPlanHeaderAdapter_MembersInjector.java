package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryExistingPlanHeaderAdapter_MembersInjector implements sk0.b<ItineraryExistingPlanHeaderAdapter> {
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryExistingPlanHeaderAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static sk0.b<ItineraryExistingPlanHeaderAdapter> create(tk0.j<RecommenderThemer> jVar) {
        return new ItineraryExistingPlanHeaderAdapter_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryExistingPlanHeaderAdapter itineraryExistingPlanHeaderAdapter, RecommenderThemer recommenderThemer) {
        itineraryExistingPlanHeaderAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryExistingPlanHeaderAdapter itineraryExistingPlanHeaderAdapter) {
        injectRecommenderThemer(itineraryExistingPlanHeaderAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
