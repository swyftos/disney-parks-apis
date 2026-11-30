package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class GeniePlusAnalytics_Factory implements e<GeniePlusAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private GeniePlusAnalytics_Factory(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3, j<DestinationCode> jVar4, j<RecommenderThemer> jVar5) {
        this.timeProvider = jVar;
        this.analyticsUtilsProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.destinationCodeProvider = jVar4;
        this.recommenderThemerProvider = jVar5;
    }

    public static GeniePlusAnalytics_Factory create(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3, j<DestinationCode> jVar4, j<RecommenderThemer> jVar5) {
        return new GeniePlusAnalytics_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static GeniePlusAnalytics newInstance(x xVar, AnalyticsUtils analyticsUtils, k kVar, DestinationCode destinationCode, RecommenderThemer recommenderThemer) {
        return new GeniePlusAnalytics(xVar, analyticsUtils, kVar, destinationCode, recommenderThemer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusAnalytics m45get() {
        return newInstance((x) this.timeProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
