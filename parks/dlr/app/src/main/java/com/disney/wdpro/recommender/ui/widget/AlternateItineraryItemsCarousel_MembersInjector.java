package com.disney.wdpro.recommender.ui.widget;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class AlternateItineraryItemsCarousel_MembersInjector implements b<AlternateItineraryItemsCarousel> {
    private final j<RecommenderThemer> recommenderThemerProvider;

    private AlternateItineraryItemsCarousel_MembersInjector(j<RecommenderThemer> jVar) {
        this.recommenderThemerProvider = jVar;
    }

    public static b<AlternateItineraryItemsCarousel> create(j<RecommenderThemer> jVar) {
        return new AlternateItineraryItemsCarousel_MembersInjector(jVar);
    }

    public static void injectRecommenderThemer(AlternateItineraryItemsCarousel alternateItineraryItemsCarousel, RecommenderThemer recommenderThemer) {
        alternateItineraryItemsCarousel.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(AlternateItineraryItemsCarousel alternateItineraryItemsCarousel) {
        injectRecommenderThemer(alternateItineraryItemsCarousel, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
