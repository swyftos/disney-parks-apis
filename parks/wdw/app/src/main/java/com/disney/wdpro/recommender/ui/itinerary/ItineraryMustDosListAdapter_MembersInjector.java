package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryMustDosListAdapter_MembersInjector implements im0.b<ItineraryMustDosListAdapter> {
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryMustDosListAdapter_MembersInjector(jm0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static im0.b<ItineraryMustDosListAdapter> create(jm0.j<RecommenderThemer> jVar) {
        return new ItineraryMustDosListAdapter_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryMustDosListAdapter itineraryMustDosListAdapter, RecommenderThemer recommenderThemer) {
        itineraryMustDosListAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryMustDosListAdapter itineraryMustDosListAdapter) {
        injectRecommenderThemer(itineraryMustDosListAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
