package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryRCListAdapter_MembersInjector implements im0.b<ItineraryRCListAdapter> {
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryRCListAdapter_MembersInjector(jm0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static im0.b<ItineraryRCListAdapter> create(jm0.j<RecommenderThemer> jVar) {
        return new ItineraryRCListAdapter_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryRCListAdapter itineraryRCListAdapter, RecommenderThemer recommenderThemer) {
        itineraryRCListAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryRCListAdapter itineraryRCListAdapter) {
        injectRecommenderThemer(itineraryRCListAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
