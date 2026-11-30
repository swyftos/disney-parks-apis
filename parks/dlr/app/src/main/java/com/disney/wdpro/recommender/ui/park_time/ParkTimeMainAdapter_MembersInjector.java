package com.disney.wdpro.recommender.ui.park_time;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursUseCase;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ParkTimeMainAdapter_MembersInjector implements sk0.b<ParkTimeMainAdapter> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<FacilityManager> facilityManagerProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<RecommenderParkHoppingHoursUseCase> parkHoppingHoursUseCaseProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<SelectParkAnalytics> selectParkAnalyticsProvider;
    private final j<x> timeProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ParkTimeMainAdapter_MembersInjector(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<x> jVar3, j<SelectParkAnalytics> jVar4, j<LiveConfigurations> jVar5, j<DateTimeUtils> jVar6, j<u1.c> jVar7, j<RecommenderParkHoppingHoursUseCase> jVar8, j<MAParkAppConfiguration> jVar9) {
        this.recommenderThemerProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.timeProvider = jVar3;
        this.selectParkAnalyticsProvider = jVar4;
        this.liveConfigurationsProvider = jVar5;
        this.dateTimeUtilsProvider = jVar6;
        this.viewModelFactoryProvider = jVar7;
        this.parkHoppingHoursUseCaseProvider = jVar8;
        this.parkAppConfigurationProvider = jVar9;
    }

    public static sk0.b<ParkTimeMainAdapter> create(j<RecommenderThemer> jVar, j<FacilityManager> jVar2, j<x> jVar3, j<SelectParkAnalytics> jVar4, j<LiveConfigurations> jVar5, j<DateTimeUtils> jVar6, j<u1.c> jVar7, j<RecommenderParkHoppingHoursUseCase> jVar8, j<MAParkAppConfiguration> jVar9) {
        return new ParkTimeMainAdapter_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectDateTimeUtils(ParkTimeMainAdapter parkTimeMainAdapter, DateTimeUtils dateTimeUtils) {
        parkTimeMainAdapter.dateTimeUtils = dateTimeUtils;
    }

    public static void injectFacilityManager(ParkTimeMainAdapter parkTimeMainAdapter, FacilityManager facilityManager) {
        parkTimeMainAdapter.facilityManager = facilityManager;
    }

    public static void injectLiveConfigurations(ParkTimeMainAdapter parkTimeMainAdapter, LiveConfigurations liveConfigurations) {
        parkTimeMainAdapter.liveConfigurations = liveConfigurations;
    }

    public static void injectParkAppConfiguration(ParkTimeMainAdapter parkTimeMainAdapter, MAParkAppConfiguration mAParkAppConfiguration) {
        parkTimeMainAdapter.parkAppConfiguration = mAParkAppConfiguration;
    }

    public static void injectParkHoppingHoursUseCase(ParkTimeMainAdapter parkTimeMainAdapter, RecommenderParkHoppingHoursUseCase recommenderParkHoppingHoursUseCase) {
        parkTimeMainAdapter.parkHoppingHoursUseCase = recommenderParkHoppingHoursUseCase;
    }

    public static void injectRecommenderThemer(ParkTimeMainAdapter parkTimeMainAdapter, RecommenderThemer recommenderThemer) {
        parkTimeMainAdapter.recommenderThemer = recommenderThemer;
    }

    public static void injectSelectParkAnalytics(ParkTimeMainAdapter parkTimeMainAdapter, SelectParkAnalytics selectParkAnalytics) {
        parkTimeMainAdapter.selectParkAnalytics = selectParkAnalytics;
    }

    public static void injectTime(ParkTimeMainAdapter parkTimeMainAdapter, x xVar) {
        parkTimeMainAdapter.time = xVar;
    }

    public static void injectViewModelFactory(ParkTimeMainAdapter parkTimeMainAdapter, u1.c cVar) {
        parkTimeMainAdapter.viewModelFactory = cVar;
    }

    public void injectMembers(ParkTimeMainAdapter parkTimeMainAdapter) {
        injectRecommenderThemer(parkTimeMainAdapter, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectFacilityManager(parkTimeMainAdapter, (FacilityManager) this.facilityManagerProvider.get());
        injectTime(parkTimeMainAdapter, (x) this.timeProvider.get());
        injectSelectParkAnalytics(parkTimeMainAdapter, (SelectParkAnalytics) this.selectParkAnalyticsProvider.get());
        injectLiveConfigurations(parkTimeMainAdapter, (LiveConfigurations) this.liveConfigurationsProvider.get());
        injectDateTimeUtils(parkTimeMainAdapter, (DateTimeUtils) this.dateTimeUtilsProvider.get());
        injectViewModelFactory(parkTimeMainAdapter, (u1.c) this.viewModelFactoryProvider.get());
        injectParkHoppingHoursUseCase(parkTimeMainAdapter, (RecommenderParkHoppingHoursUseCase) this.parkHoppingHoursUseCaseProvider.get());
        injectParkAppConfiguration(parkTimeMainAdapter, (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
