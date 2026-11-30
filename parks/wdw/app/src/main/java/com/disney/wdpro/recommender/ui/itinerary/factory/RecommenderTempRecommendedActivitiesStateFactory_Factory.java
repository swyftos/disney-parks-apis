package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class RecommenderTempRecommendedActivitiesStateFactory_Factory implements e<RecommenderTempRecommendedActivitiesStateFactory> {
    private final j<o> crashHelperProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private RecommenderTempRecommendedActivitiesStateFactory_Factory(j<o> jVar, j<RecommenderThemer> jVar2) {
        this.crashHelperProvider = jVar;
        this.recommenderThemerProvider = jVar2;
    }

    public static RecommenderTempRecommendedActivitiesStateFactory_Factory create(j<o> jVar, j<RecommenderThemer> jVar2) {
        return new RecommenderTempRecommendedActivitiesStateFactory_Factory(jVar, jVar2);
    }

    public static RecommenderTempRecommendedActivitiesStateFactory newInstance(o oVar, RecommenderThemer recommenderThemer) {
        return new RecommenderTempRecommendedActivitiesStateFactory(oVar, recommenderThemer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderTempRecommendedActivitiesStateFactory m62get() {
        return newInstance((o) this.crashHelperProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
