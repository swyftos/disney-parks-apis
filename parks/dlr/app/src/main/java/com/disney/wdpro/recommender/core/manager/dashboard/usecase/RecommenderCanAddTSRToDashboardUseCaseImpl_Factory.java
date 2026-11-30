package com.disney.wdpro.recommender.core.manager.dashboard.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderCanAddTSRToDashboardUseCaseImpl_Factory implements e<RecommenderCanAddTSRToDashboardUseCaseImpl> {
    private final j<o> crashHelperProvider;
    private final j<x> timeProvider;

    private RecommenderCanAddTSRToDashboardUseCaseImpl_Factory(j<x> jVar, j<o> jVar2) {
        this.timeProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderCanAddTSRToDashboardUseCaseImpl_Factory create(j<x> jVar, j<o> jVar2) {
        return new RecommenderCanAddTSRToDashboardUseCaseImpl_Factory(jVar, jVar2);
    }

    public static RecommenderCanAddTSRToDashboardUseCaseImpl newInstance(x xVar, o oVar) {
        return new RecommenderCanAddTSRToDashboardUseCaseImpl(xVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderCanAddTSRToDashboardUseCaseImpl m148get() {
        return newInstance((x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
