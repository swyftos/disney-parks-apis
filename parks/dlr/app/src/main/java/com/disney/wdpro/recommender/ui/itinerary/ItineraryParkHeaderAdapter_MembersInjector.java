package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryParkHeaderAdapter_MembersInjector implements sk0.b<ItineraryParkHeaderAdapter> {
    private final tk0.j<FacilityManager> facilityManagerProvider;
    private final tk0.j<ItineraryAnalytics> itineraryAnalyticsProvider;
    private final tk0.j<OldOnboardingViewModel> onboardingViewModelProvider;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderThemer> recommenderThemerProvider;

    private ItineraryParkHeaderAdapter_MembersInjector(tk0.j<PicassoUtils> jVar, tk0.j<RecommenderThemer> jVar2, tk0.j<FacilityManager> jVar3, tk0.j<ItineraryAnalytics> jVar4, tk0.j<OldOnboardingViewModel> jVar5) {
        this.picassoUtilsProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.facilityManagerProvider = jVar3;
        this.itineraryAnalyticsProvider = jVar4;
        this.onboardingViewModelProvider = jVar5;
    }

    public static sk0.b<ItineraryParkHeaderAdapter> create(tk0.j<PicassoUtils> jVar, tk0.j<RecommenderThemer> jVar2, tk0.j<FacilityManager> jVar3, tk0.j<ItineraryAnalytics> jVar4, tk0.j<OldOnboardingViewModel> jVar5) {
        return new ItineraryParkHeaderAdapter_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectFacilityManager(ItineraryParkHeaderAdapter itineraryParkHeaderAdapter, FacilityManager facilityManager) {
        itineraryParkHeaderAdapter.facilityManager = facilityManager;
    }

    public static void injectItineraryAnalytics(ItineraryParkHeaderAdapter itineraryParkHeaderAdapter, ItineraryAnalytics itineraryAnalytics) {
        itineraryParkHeaderAdapter.itineraryAnalytics = itineraryAnalytics;
    }

    public static void injectOnboardingViewModel(ItineraryParkHeaderAdapter itineraryParkHeaderAdapter, OldOnboardingViewModel oldOnboardingViewModel) {
        itineraryParkHeaderAdapter.onboardingViewModel = oldOnboardingViewModel;
    }

    public static void injectPicassoUtils(ItineraryParkHeaderAdapter itineraryParkHeaderAdapter, PicassoUtils picassoUtils) {
        itineraryParkHeaderAdapter.picassoUtils = picassoUtils;
    }

    public static void injectRecommenderThemer(ItineraryParkHeaderAdapter itineraryParkHeaderAdapter, RecommenderThemer recommenderThemer) {
        itineraryParkHeaderAdapter.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(ItineraryParkHeaderAdapter itineraryParkHeaderAdapter) {
        injectPicassoUtils(itineraryParkHeaderAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectRecommenderThemer(itineraryParkHeaderAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectFacilityManager(itineraryParkHeaderAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectItineraryAnalytics(itineraryParkHeaderAdapter, (ItineraryAnalytics) this.itineraryAnalyticsProvider.get());
        injectOnboardingViewModel(itineraryParkHeaderAdapter, (OldOnboardingViewModel) this.onboardingViewModelProvider.get());
    }
}
