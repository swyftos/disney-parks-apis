package com.disney.wdpro.recommender.core.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class AnalyticsUtils_Factory implements e<AnalyticsUtils> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private AnalyticsUtils_Factory(j<x> jVar, j<DateTimeUtils> jVar2, j<RecommenderThemer> jVar3, j<DestinationCode> jVar4, j<l> jVar5) {
        this.timeProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.recommenderThemerProvider = jVar3;
        this.destinationCodeProvider = jVar4;
        this.facilityRepositoryProvider = jVar5;
    }

    public static AnalyticsUtils_Factory create(j<x> jVar, j<DateTimeUtils> jVar2, j<RecommenderThemer> jVar3, j<DestinationCode> jVar4, j<l> jVar5) {
        return new AnalyticsUtils_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static AnalyticsUtils newInstance(x xVar, DateTimeUtils dateTimeUtils, RecommenderThemer recommenderThemer, DestinationCode destinationCode, l lVar) {
        return new AnalyticsUtils(xVar, dateTimeUtils, recommenderThemer, destinationCode, lVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsUtils m42get() {
        return newInstance((x) this.timeProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (l) this.facilityRepositoryProvider.get());
    }
}
