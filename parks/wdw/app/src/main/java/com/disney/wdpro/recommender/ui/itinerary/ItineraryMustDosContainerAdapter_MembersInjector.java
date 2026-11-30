package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: classes26.dex */
public final class ItineraryMustDosContainerAdapter_MembersInjector implements im0.b<ItineraryMustDosContainerAdapter> {
    private final jm0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final jm0.j<PicassoUtils> picassoUtilsProvider;
    private final jm0.j<RecommenderThemer> recommenderThemerProvider;
    private final jm0.j<OldOnboardingViewModel> viewModelProvider;

    private ItineraryMustDosContainerAdapter_MembersInjector(jm0.j<RecommenderThemer> jVar, jm0.j<PicassoUtils> jVar2, jm0.j<ItineraryAnalytics> jVar3, jm0.j<OldOnboardingViewModel> jVar4) {
        this.recommenderThemerProvider = jVar;
        this.picassoUtilsProvider = jVar2;
        this.itineraryAnalyticsProvider = jVar3;
        this.viewModelProvider = jVar4;
    }

    public static im0.b<ItineraryMustDosContainerAdapter> create(jm0.j<RecommenderThemer> jVar, jm0.j<PicassoUtils> jVar2, jm0.j<ItineraryAnalytics> jVar3, jm0.j<OldOnboardingViewModel> jVar4) {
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
