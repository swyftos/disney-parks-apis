package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryRecommendationsContainerAdapter_ItineraryRecommendationsContainerAdapterViewHolder_MembersInjector implements im0.b<ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder> {
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryRecommendationsContainerAdapter_ItineraryRecommendationsContainerAdapterViewHolder_MembersInjector(jm0.j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static im0.b<ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder> create(jm0.j<RecommenderThemer> jVar) {
        return new ItineraryRecommendationsContainerAdapter_ItineraryRecommendationsContainerAdapterViewHolder_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder itineraryRecommendationsContainerAdapterViewHolder, RecommenderThemer recommenderThemer) {
        itineraryRecommendationsContainerAdapterViewHolder.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder itineraryRecommendationsContainerAdapterViewHolder) {
        injectRecommenderThemer(itineraryRecommendationsContainerAdapterViewHolder, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
