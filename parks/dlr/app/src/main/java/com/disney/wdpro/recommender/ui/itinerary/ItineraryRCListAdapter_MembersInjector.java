package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryRCListAdapter_MembersInjector implements sk0.b<ItineraryRCListAdapter> {
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryRCListAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static sk0.b<ItineraryRCListAdapter> create(tk0.j<RecommenderThemer> jVar) {
        return new ItineraryRCListAdapter_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryRCListAdapter itineraryRCListAdapter, RecommenderThemer recommenderThemer) {
        itineraryRCListAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryRCListAdapter itineraryRCListAdapter) {
        injectRecommenderThemer(itineraryRCListAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
