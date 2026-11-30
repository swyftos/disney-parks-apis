package com.disney.wdpro.recommender.core.manager;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;
import yn.c0;
import yn.l;
import yn.m;
import yn.q;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FacilityManagerImpl_Factory implements e<FacilityManagerImpl> {
    private final j<StickyEventBus> busProvider;
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<c0> facilitySchedulesRepositoryProvider;
    private final j<m> facilityStatusRepositoryProvider;
    private final j<q> forecastedWaitTimeRepositoryProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<RecommenderThemer> themerProvider;
    private final j<x> timeProvider;

    private FacilityManagerImpl_Factory(j<StickyEventBus> jVar, j<l> jVar2, j<m> jVar3, j<c0> jVar4, j<q> jVar5, j<Context> jVar6, j<LiveConfigurations> jVar7, j<x> jVar8, j<RecommenderThemer> jVar9, j<DateTimeUtils> jVar10) {
        this.busProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.facilityStatusRepositoryProvider = jVar3;
        this.facilitySchedulesRepositoryProvider = jVar4;
        this.forecastedWaitTimeRepositoryProvider = jVar5;
        this.contextProvider = jVar6;
        this.liveConfigurationsProvider = jVar7;
        this.timeProvider = jVar8;
        this.themerProvider = jVar9;
        this.dateTimeUtilsProvider = jVar10;
    }

    public static FacilityManagerImpl_Factory create(j<StickyEventBus> jVar, j<l> jVar2, j<m> jVar3, j<c0> jVar4, j<q> jVar5, j<Context> jVar6, j<LiveConfigurations> jVar7, j<x> jVar8, j<RecommenderThemer> jVar9, j<DateTimeUtils> jVar10) {
        return new FacilityManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static FacilityManagerImpl newInstance(StickyEventBus stickyEventBus, l lVar, m mVar, c0 c0Var, q qVar, Context context, LiveConfigurations liveConfigurations, x xVar, RecommenderThemer recommenderThemer, DateTimeUtils dateTimeUtils) {
        return new FacilityManagerImpl(stickyEventBus, lVar, mVar, c0Var, qVar, context, liveConfigurations, xVar, recommenderThemer, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityManagerImpl m135get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (l) this.facilityRepositoryProvider.get(), (m) this.facilityStatusRepositoryProvider.get(), (c0) this.facilitySchedulesRepositoryProvider.get(), (q) this.forecastedWaitTimeRepositoryProvider.get(), (Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (x) this.timeProvider.get(), (RecommenderThemer) this.themerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
