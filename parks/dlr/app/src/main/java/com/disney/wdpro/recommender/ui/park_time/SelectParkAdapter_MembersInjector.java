package com.disney.wdpro.recommender.ui.park_time;

import androidx.lifecycle.u1;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class SelectParkAdapter_MembersInjector implements sk0.b<SelectParkAdapter> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<SelectParkAnalytics> selectParkAnalyticsProvider;
    private final j<RecommenderThemer> themerProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private SelectParkAdapter_MembersInjector(j<PicassoUtils> jVar, j<RecommenderThemer> jVar2, j<FacilityManager> jVar3, j<SelectParkAnalytics> jVar4, j<u1.c> jVar5) {
        this.picassoUtilsProvider = jVar;
        this.themerProvider = jVar2;
        this.facilityManagerProvider = jVar3;
        this.selectParkAnalyticsProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
    }

    public static sk0.b<SelectParkAdapter> create(j<PicassoUtils> jVar, j<RecommenderThemer> jVar2, j<FacilityManager> jVar3, j<SelectParkAnalytics> jVar4, j<u1.c> jVar5) {
        return new SelectParkAdapter_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectFacilityManager(SelectParkAdapter selectParkAdapter, FacilityManager facilityManager) {
        selectParkAdapter.facilityManager = facilityManager;
    }

    public static void injectPicassoUtils(SelectParkAdapter selectParkAdapter, PicassoUtils picassoUtils) {
        selectParkAdapter.picassoUtils = picassoUtils;
    }

    public static void injectSelectParkAnalytics(SelectParkAdapter selectParkAdapter, SelectParkAnalytics selectParkAnalytics) {
        selectParkAdapter.selectParkAnalytics = selectParkAnalytics;
    }

    public static void injectThemer(SelectParkAdapter selectParkAdapter, RecommenderThemer recommenderThemer) {
        selectParkAdapter.themer = recommenderThemer;
    }

    public static void injectViewModelFactory(SelectParkAdapter selectParkAdapter, u1.c cVar) {
        selectParkAdapter.viewModelFactory = cVar;
    }

    public void injectMembers(SelectParkAdapter selectParkAdapter) {
        injectPicassoUtils(selectParkAdapter, (PicassoUtils) this.picassoUtilsProvider.get());
        injectThemer(selectParkAdapter, (RecommenderThemer) this.themerProvider.get());
        injectFacilityManager(selectParkAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectSelectParkAnalytics(selectParkAdapter, (SelectParkAnalytics) this.selectParkAnalyticsProvider.get());
        injectViewModelFactory(selectParkAdapter, (u1.c) this.viewModelFactoryProvider.get());
    }
}
