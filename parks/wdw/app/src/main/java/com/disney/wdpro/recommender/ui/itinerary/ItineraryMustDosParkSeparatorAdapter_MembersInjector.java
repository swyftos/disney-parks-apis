package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryMustDosParkSeparatorAdapter_MembersInjector implements im0.b<ItineraryMustDosParkSeparatorAdapter> {
    private final jm0.j<PicassoUtils> picassoUtilsProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryMustDosParkSeparatorAdapter_MembersInjector(jm0.j<PicassoUtils> jVar, jm0.j<RecommenderThemer> jVar2) {
        this.picassoUtilsProvider = jVar;
        this.recommenderThemerProvider = jVar2;
    }

    public static im0.b<ItineraryMustDosParkSeparatorAdapter> create(jm0.j<PicassoUtils> jVar, jm0.j<RecommenderThemer> jVar2) {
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
