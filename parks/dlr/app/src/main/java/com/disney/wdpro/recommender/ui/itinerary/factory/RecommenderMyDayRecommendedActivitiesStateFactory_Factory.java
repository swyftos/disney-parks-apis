package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderMyDayRecommendedActivitiesStateFactory_Factory implements e<RecommenderMyDayRecommendedActivitiesStateFactory> {
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private RecommenderMyDayRecommendedActivitiesStateFactory_Factory(j<o> jVar, j<RecommenderThemer> jVar2, j<DateTimeUtils> jVar3) {
        this.crashHelperProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.dateTimeUtilsProvider = jVar3;
    }

    public static RecommenderMyDayRecommendedActivitiesStateFactory_Factory create(j<o> jVar, j<RecommenderThemer> jVar2, j<DateTimeUtils> jVar3) {
        return new RecommenderMyDayRecommendedActivitiesStateFactory_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderMyDayRecommendedActivitiesStateFactory newInstance(o oVar, RecommenderThemer recommenderThemer, DateTimeUtils dateTimeUtils) {
        return new RecommenderMyDayRecommendedActivitiesStateFactory(oVar, recommenderThemer, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMyDayRecommendedActivitiesStateFactory m59get() {
        return newInstance((o) this.crashHelperProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
