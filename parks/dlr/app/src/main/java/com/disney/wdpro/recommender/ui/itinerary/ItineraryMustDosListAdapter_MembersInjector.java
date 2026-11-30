package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryMustDosListAdapter_MembersInjector implements sk0.b<ItineraryMustDosListAdapter> {
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryMustDosListAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static sk0.b<ItineraryMustDosListAdapter> create(tk0.j<RecommenderThemer> jVar) {
        return new ItineraryMustDosListAdapter_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryMustDosListAdapter itineraryMustDosListAdapter, RecommenderThemer recommenderThemer) {
        itineraryMustDosListAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryMustDosListAdapter itineraryMustDosListAdapter) {
        injectRecommenderThemer(itineraryMustDosListAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
