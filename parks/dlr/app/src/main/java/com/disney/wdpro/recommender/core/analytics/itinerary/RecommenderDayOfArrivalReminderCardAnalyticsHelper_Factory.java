package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderDayOfArrivalReminderCardAnalyticsHelper_Factory implements e<RecommenderDayOfArrivalReminderCardAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private RecommenderDayOfArrivalReminderCardAnalyticsHelper_Factory(j<k> jVar, j<RecommenderThemer> jVar2, j<x> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static RecommenderDayOfArrivalReminderCardAnalyticsHelper_Factory create(j<k> jVar, j<RecommenderThemer> jVar2, j<x> jVar3) {
        return new RecommenderDayOfArrivalReminderCardAnalyticsHelper_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderDayOfArrivalReminderCardAnalyticsHelper newInstance(k kVar, RecommenderThemer recommenderThemer, x xVar) {
        return new RecommenderDayOfArrivalReminderCardAnalyticsHelper(kVar, recommenderThemer, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderDayOfArrivalReminderCardAnalyticsHelper m48get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (x) this.timeProvider.get());
    }
}
