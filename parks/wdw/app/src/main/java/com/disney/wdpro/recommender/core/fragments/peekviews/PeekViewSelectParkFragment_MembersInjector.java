package com.disney.wdpro.recommender.core.fragments.peekviews;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;

/* JADX INFO: loaded from: classes25.dex */
public final class PeekViewSelectParkFragment_MembersInjector implements im0.b<PeekViewSelectParkFragment> {
    private final jm0.j<SelectParkAnalytics> selectParkAnalyticsProvider;
    private final jm0.j<RecommenderThemer> themerProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private PeekViewSelectParkFragment_MembersInjector(jm0.j<RecommenderThemer> jVar, jm0.j<x> jVar2, jm0.j<SelectParkAnalytics> jVar3, jm0.j<u1.c> jVar4) {
        this.themerProvider = jVar;
        this.timeProvider = jVar2;
        this.selectParkAnalyticsProvider = jVar3;
        this.viewModelFactoryProvider = jVar4;
    }

    public static im0.b<PeekViewSelectParkFragment> create(jm0.j<RecommenderThemer> jVar, jm0.j<x> jVar2, jm0.j<SelectParkAnalytics> jVar3, jm0.j<u1.c> jVar4) {
        return new PeekViewSelectParkFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectSelectParkAnalytics(PeekViewSelectParkFragment peekViewSelectParkFragment, SelectParkAnalytics selectParkAnalytics) {
        peekViewSelectParkFragment.selectParkAnalytics = selectParkAnalytics;
    }

    public static void injectViewModelFactory(PeekViewSelectParkFragment peekViewSelectParkFragment, u1.c cVar) {
        peekViewSelectParkFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PeekViewSelectParkFragment peekViewSelectParkFragment) {
        PeekViewModalFragment_MembersInjector.injectThemer(peekViewSelectParkFragment, (RecommenderThemer) this.themerProvider.get());
        PeekViewModalFragment_MembersInjector.injectTime(peekViewSelectParkFragment, (x) this.timeProvider.get());
        injectSelectParkAnalytics(peekViewSelectParkFragment, (SelectParkAnalytics) this.selectParkAnalyticsProvider.get());
        injectViewModelFactory(peekViewSelectParkFragment, (u1.c) this.viewModelFactoryProvider.get());
    }
}
