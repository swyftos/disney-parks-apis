package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryMustDosDelegateAdapter_MembersInjector implements sk0.b<ItineraryMustDosDelegateAdapter> {
    private final tk0.j<RecommenderThemer> themerProvider;

    private ItineraryMustDosDelegateAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar) {
        this.themerProvider = jVar;
    }

    public static sk0.b<ItineraryMustDosDelegateAdapter> create(tk0.j<RecommenderThemer> jVar) {
        return new ItineraryMustDosDelegateAdapter_MembersInjector(jVar);
    }

    public static void injectThemer(ItineraryMustDosDelegateAdapter itineraryMustDosDelegateAdapter, RecommenderThemer recommenderThemer) {
        itineraryMustDosDelegateAdapter.themer = recommenderThemer;
    }

    public void injectMembers(ItineraryMustDosDelegateAdapter itineraryMustDosDelegateAdapter) {
        injectThemer(itineraryMustDosDelegateAdapter, (RecommenderThemer) this.themerProvider.get());
    }
}
