package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryMustDosContainerAdapter_MembersInjector implements sk0.b<ItineraryMustDosContainerAdapter> {
    private final tk0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;
    private final tk0.j<OldOnboardingViewModel> viewModelProvider;

    private ItineraryMustDosContainerAdapter_MembersInjector(tk0.j<RecommenderThemer> jVar, tk0.j<PicassoUtils> jVar2, tk0.j<ItineraryAnalytics> jVar3, tk0.j<OldOnboardingViewModel> jVar4) {
        this.recommenderThemerProvider = jVar;
        this.picassoUtilsProvider = jVar2;
        this.itineraryAnalyticsProvider = jVar3;
        this.viewModelProvider = jVar4;
    }

    public static sk0.b<ItineraryMustDosContainerAdapter> create(tk0.j<RecommenderThemer> jVar, tk0.j<PicassoUtils> jVar2, tk0.j<ItineraryAnalytics> jVar3, tk0.j<OldOnboardingViewModel> jVar4) {
        return new ItineraryMustDosContainerAdapter_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectItineraryAnalytics(ItineraryMustDosContainerAdapter itineraryMustDosContainerAdapter, ItineraryAnalytics itineraryAnalytics) {
        itineraryMustDosContainerAdapter.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectPicassoUtils(ItineraryMustDosContainerAdapter itineraryMustDosContainerAdapter, PicassoUtils picassoUtils) {
        itineraryMustDosContainerAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(ItineraryMustDosContainerAdapter itineraryMustDosContainerAdapter, RecommenderThemer recommenderThemer) {
        itineraryMustDosContainerAdapter.recommenderThemer = recommenderThemer;
    }

    public static void injectViewModel(ItineraryMustDosContainerAdapter itineraryMustDosContainerAdapter, OldOnboardingViewModel oldOnboardingViewModel) {
        itineraryMustDosContainerAdapter.viewModel = oldOnboardingViewModel;
    }

    public void injectMembers(ItineraryMustDosContainerAdapter itineraryMustDosContainerAdapter) {
        injectRecommenderThemer(itineraryMustDosContainerAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectPicassoUtils(itineraryMustDosContainerAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectItineraryAnalytics(itineraryMustDosContainerAdapter, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
        injectViewModel(itineraryMustDosContainerAdapter, (OldOnboardingViewModel) this.viewModelProvider.get());
    }
}
