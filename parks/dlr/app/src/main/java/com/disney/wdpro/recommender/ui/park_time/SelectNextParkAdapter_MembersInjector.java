package com.disney.wdpro.recommender.ui.park_time;

import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class SelectNextParkAdapter_MembersInjector implements sk0.b<SelectNextParkAdapter> {
    private final j<SelectParkAnalytics> selectParkAnalyticsProvider;
    private final j<RecommenderThemer> themerProvider;

    private SelectNextParkAdapter_MembersInjector(j<RecommenderThemer> jVar, j<SelectParkAnalytics> jVar2) {
        this.themerProvider = jVar;
        this.selectParkAnalyticsProvider = jVar2;
    }

    public static sk0.b<SelectNextParkAdapter> create(j<RecommenderThemer> jVar, j<SelectParkAnalytics> jVar2) {
        return new SelectNextParkAdapter_MembersInjector(jVar, jVar2);
    }

    public static void injectSelectParkAnalytics(SelectNextParkAdapter selectNextParkAdapter, SelectParkAnalytics selectParkAnalytics) {
        selectNextParkAdapter.selectParkAnalytics = selectParkAnalytics;
    }

    public static void injectThemer(SelectNextParkAdapter selectNextParkAdapter, RecommenderThemer recommenderThemer) {
        selectNextParkAdapter.themer = recommenderThemer;
    }

    public void injectMembers(SelectNextParkAdapter selectNextParkAdapter) {
        injectThemer(selectNextParkAdapter, (RecommenderThemer) this.themerProvider.get());
        injectSelectParkAnalytics(selectNextParkAdapter, (SelectParkAnalytics) this.selectParkAnalyticsProvider.get());
    }
}
