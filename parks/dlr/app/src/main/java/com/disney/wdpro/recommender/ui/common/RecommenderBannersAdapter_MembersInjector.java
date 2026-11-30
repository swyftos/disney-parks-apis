package com.disney.wdpro.recommender.ui.common;

import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderBannersAdapter_MembersInjector implements sk0.b<RecommenderBannersAdapter> {
    private final tk0.j<AnalyticsUtils> analyticsUtilsProvider;
    private final tk0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<OldOnboardingViewModel> viewModelProvider;

    private RecommenderBannersAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar, tk0.j<ItineraryAnalytics> jVar2, tk0.j<AnalyticsUtils> jVar3, tk0.j<PicassoUtils> jVar4, tk0.j<OldOnboardingViewModel> jVar5) {
        this.recommenderThemerProvider = jVar;
        this.itineraryAnalyticsProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
        this.picassoUtilsProvider = jVar4;
        this.viewModelProvider = jVar5;
    }

    public static sk0.b<RecommenderBannersAdapter> create(tk0.j<RecommenderThemer> jVar, tk0.j<ItineraryAnalytics> jVar2, tk0.j<AnalyticsUtils> jVar3, tk0.j<PicassoUtils> jVar4, tk0.j<OldOnboardingViewModel> jVar5) {
        return new RecommenderBannersAdapter_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectAnalyticsUtils(RecommenderBannersAdapter recommenderBannersAdapter, AnalyticsUtils analyticsUtils) {
        recommenderBannersAdapter.analyticsUtils = analyticsUtils;
    }

    public static void injectItineraryAnalytics(RecommenderBannersAdapter recommenderBannersAdapter, ItineraryAnalytics itineraryAnalytics) {
        recommenderBannersAdapter.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectPicassoUtils(RecommenderBannersAdapter recommenderBannersAdapter, PicassoUtils picassoUtils) {
        recommenderBannersAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(RecommenderBannersAdapter recommenderBannersAdapter, RecommenderThemer recommenderThemer) {
        recommenderBannersAdapter.recommenderThemer = recommenderThemer;
    }

    public static void injectViewModel(RecommenderBannersAdapter recommenderBannersAdapter, OldOnboardingViewModel oldOnboardingViewModel) {
        recommenderBannersAdapter.viewModel = oldOnboardingViewModel;
    }

    public void injectMembers(RecommenderBannersAdapter recommenderBannersAdapter) {
        injectRecommenderThemer(recommenderBannersAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectItineraryAnalytics(recommenderBannersAdapter, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
        injectAnalyticsUtils(recommenderBannersAdapter, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectPicassoUtils(recommenderBannersAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectViewModel(recommenderBannersAdapter, (OldOnboardingViewModel) this.viewModelProvider.get());
    }
}
