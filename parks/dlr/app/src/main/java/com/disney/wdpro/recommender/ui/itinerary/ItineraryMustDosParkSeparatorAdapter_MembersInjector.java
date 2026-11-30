package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryMustDosParkSeparatorAdapter_MembersInjector implements sk0.b<ItineraryMustDosParkSeparatorAdapter> {
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryMustDosParkSeparatorAdapter_MembersInjector(tk0.j<PicassoUtils> jVar, tk0.j<RecommenderThemer> jVar2) {
        this.picassoUtilsProvider = jVar;
        this.recommenderThemerProvider = jVar2;
    }

    public static sk0.b<ItineraryMustDosParkSeparatorAdapter> create(tk0.j<PicassoUtils> jVar, tk0.j<RecommenderThemer> jVar2) {
        return new ItineraryMustDosParkSeparatorAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectPicassoUtils(ItineraryMustDosParkSeparatorAdapter itineraryMustDosParkSeparatorAdapter, PicassoUtils picassoUtils) {
        itineraryMustDosParkSeparatorAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(ItineraryMustDosParkSeparatorAdapter itineraryMustDosParkSeparatorAdapter, RecommenderThemer recommenderThemer) {
        itineraryMustDosParkSeparatorAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryMustDosParkSeparatorAdapter itineraryMustDosParkSeparatorAdapter) {
        injectPicassoUtils(itineraryMustDosParkSeparatorAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectRecommenderThemer(itineraryMustDosParkSeparatorAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
