package com.disney.wdpro.recommender.core.fragments.peekviews;

import com.disney.wdpro.recommender.core.analytics.itinerary.SwapExperienceAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes25.dex */
public final class SwapExperiencesModalFragment_MembersInjector implements im0.b<SwapExperiencesModalFragment> {
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<SwapExperienceAnalytics> swapExperienceAnalyticsProvider;

    private SwapExperiencesModalFragment_MembersInjector(jm0.j<SwapExperienceAnalytics> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<RecommenderThemer> jVar3) {
        this.swapExperienceAnalyticsProvider = jVar;
        this.busProvider = jVar2;
        this.recommenderThemerProvider = jVar3;
    }

    public static im0.b<SwapExperiencesModalFragment> create(jm0.j<SwapExperienceAnalytics> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<RecommenderThemer> jVar3) {
        return new SwapExperiencesModalFragment_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectBus(SwapExperiencesModalFragment swapExperiencesModalFragment, StickyEventBus stickyEventBus) {
        swapExperiencesModalFragment.bus = stickyEventBus;
    }

    public static void injectRecommenderThemer(SwapExperiencesModalFragment swapExperiencesModalFragment, RecommenderThemer recommenderThemer) {
        swapExperiencesModalFragment.recommenderThemer = recommenderThemer;
    }

    public static void injectSwapExperienceAnalytics(SwapExperiencesModalFragment swapExperiencesModalFragment, SwapExperienceAnalytics swapExperienceAnalytics) {
        swapExperiencesModalFragment.swapExperienceAnalytics = swapExperienceAnalytics;
    }

    public void injectMembers(SwapExperiencesModalFragment swapExperiencesModalFragment) {
        injectSwapExperienceAnalytics(swapExperiencesModalFragment, (SwapExperienceAnalytics) this.swapExperienceAnalyticsProvider.get());
        injectBus(swapExperiencesModalFragment, (StickyEventBus) this.busProvider.get());
        injectRecommenderThemer(swapExperiencesModalFragment, (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
