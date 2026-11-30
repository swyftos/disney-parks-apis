package com.disney.wdpro.recommender.domain.park_hopping_hours.usecase;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderParkHoppingHoursUseCase_Factory implements e<RecommenderParkHoppingHoursUseCase> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private RecommenderParkHoppingHoursUseCase_Factory(j<LiveConfigurations> jVar, j<RecommenderThemer> jVar2, j<x> jVar3, j<FacilityManager> jVar4) {
        this.liveConfigurationsProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.timeProvider = jVar3;
        this.facilityManagerProvider = jVar4;
    }

    public static RecommenderParkHoppingHoursUseCase_Factory create(j<LiveConfigurations> jVar, j<RecommenderThemer> jVar2, j<x> jVar3, j<FacilityManager> jVar4) {
        return new RecommenderParkHoppingHoursUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderParkHoppingHoursUseCase newInstance(LiveConfigurations liveConfigurations, RecommenderThemer recommenderThemer, x xVar, FacilityManager facilityManager) {
        return new RecommenderParkHoppingHoursUseCase(liveConfigurations, recommenderThemer, xVar, facilityManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderParkHoppingHoursUseCase m304get() {
        return newInstance((LiveConfigurations) this.liveConfigurationsProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (x) this.timeProvider.get(), (FacilityManager) this.facilityManagerProvider.get());
    }
}
