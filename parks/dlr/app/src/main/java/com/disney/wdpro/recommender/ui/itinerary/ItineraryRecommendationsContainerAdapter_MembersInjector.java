package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryRecommendationsContainerAdapter_MembersInjector implements sk0.b<ItineraryRecommendationsContainerAdapter> {
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryRecommendationsContainerAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar, tk0.j<PicassoUtils> jVar2) {
        this.recommenderThemerProvider = jVar;
        this.picassoUtilsProvider = jVar2;
    }

    public static sk0.b<ItineraryRecommendationsContainerAdapter> create(tk0.j<RecommenderThemer> jVar, tk0.j<PicassoUtils> jVar2) {
        return new ItineraryRecommendationsContainerAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectPicassoUtils(ItineraryRecommendationsContainerAdapter itineraryRecommendationsContainerAdapter, PicassoUtils picassoUtils) {
        itineraryRecommendationsContainerAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(ItineraryRecommendationsContainerAdapter itineraryRecommendationsContainerAdapter, RecommenderThemer recommenderThemer) {
        itineraryRecommendationsContainerAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryRecommendationsContainerAdapter itineraryRecommendationsContainerAdapter) {
        injectRecommenderThemer(itineraryRecommendationsContainerAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectPicassoUtils(itineraryRecommendationsContainerAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
    }
}
