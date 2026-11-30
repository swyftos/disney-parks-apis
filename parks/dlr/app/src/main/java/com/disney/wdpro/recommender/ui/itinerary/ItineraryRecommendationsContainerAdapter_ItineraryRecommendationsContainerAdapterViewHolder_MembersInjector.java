package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryRecommendationsContainerAdapter_ItineraryRecommendationsContainerAdapterViewHolder_MembersInjector implements sk0.b<ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder> {
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryRecommendationsContainerAdapter_ItineraryRecommendationsContainerAdapterViewHolder_MembersInjector(tk0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static sk0.b<ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder> create(tk0.j<RecommenderThemer> jVar) {
        return new ItineraryRecommendationsContainerAdapter_ItineraryRecommendationsContainerAdapterViewHolder_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder itineraryRecommendationsContainerAdapterViewHolder, RecommenderThemer recommenderThemer) {
        itineraryRecommendationsContainerAdapterViewHolder.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder itineraryRecommendationsContainerAdapterViewHolder) {
        injectRecommenderThemer(itineraryRecommendationsContainerAdapterViewHolder, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
