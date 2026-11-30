package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class SubMenuAnalytics_Factory implements e<SubMenuAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private SubMenuAnalytics_Factory(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3, j<RecommenderThemer> jVar4, j<DestinationCode> jVar5, j<LinkedGuestUtils> jVar6) {
        this.timeProvider = jVar;
        this.analyticsUtilsProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.recommenderThemerProvider = jVar4;
        this.destinationCodeProvider = jVar5;
        this.linkedGuestUtilsProvider = jVar6;
    }

    public static SubMenuAnalytics_Factory create(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3, j<RecommenderThemer> jVar4, j<DestinationCode> jVar5, j<LinkedGuestUtils> jVar6) {
        return new SubMenuAnalytics_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static SubMenuAnalytics newInstance(x xVar, AnalyticsUtils analyticsUtils, k kVar, RecommenderThemer recommenderThemer, DestinationCode destinationCode, LinkedGuestUtils linkedGuestUtils) {
        return new SubMenuAnalytics(xVar, analyticsUtils, kVar, recommenderThemer, destinationCode, linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SubMenuAnalytics m53get() {
        return newInstance((x) this.timeProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
