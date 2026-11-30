package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.core.analytics.itinerary.passes.RecommenderPostPurchaseAnalyticsHelper;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderGetFacilityParkIDFromProductContentIdUseCase;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import javax.inject.Provider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPostPurchaseCardsFactory_Factory implements e<RecommenderPostPurchaseCardsFactory> {
    private final j<a> appVersionUtilsProvider;
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> getFacilityParkIDFromProductContentIdUseCaseProvider;
    private final j<String> localizedTodayLabelProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<RecommenderPostPurchaseAnalyticsHelper> postPurchaseAnalyticsHelperProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private RecommenderPostPurchaseCardsFactory_Factory(j<o> jVar, j<a> jVar2, j<DateTimeUtils> jVar3, j<x> jVar4, j<RecommenderPostPurchaseAnalyticsHelper> jVar5, j<MAParkAppConfiguration> jVar6, j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> jVar7, j<RecommenderThemer> jVar8, j<String> jVar9) {
        this.crashHelperProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.dateTimeUtilsProvider = jVar3;
        this.timeProvider = jVar4;
        this.postPurchaseAnalyticsHelperProvider = jVar5;
        this.parkAppConfigurationProvider = jVar6;
        this.getFacilityParkIDFromProductContentIdUseCaseProvider = jVar7;
        this.recommenderThemerProvider = jVar8;
        this.localizedTodayLabelProvider = jVar9;
    }

    public static RecommenderPostPurchaseCardsFactory_Factory create(j<o> jVar, j<a> jVar2, j<DateTimeUtils> jVar3, j<x> jVar4, j<RecommenderPostPurchaseAnalyticsHelper> jVar5, j<MAParkAppConfiguration> jVar6, j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> jVar7, j<RecommenderThemer> jVar8, j<String> jVar9) {
        return new RecommenderPostPurchaseCardsFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static RecommenderPostPurchaseCardsFactory newInstance(o oVar, a aVar, DateTimeUtils dateTimeUtils, x xVar, RecommenderPostPurchaseAnalyticsHelper recommenderPostPurchaseAnalyticsHelper, MAParkAppConfiguration mAParkAppConfiguration, RecommenderGetFacilityParkIDFromProductContentIdUseCase recommenderGetFacilityParkIDFromProductContentIdUseCase, RecommenderThemer recommenderThemer, Provider<String> provider) {
        return new RecommenderPostPurchaseCardsFactory(oVar, aVar, dateTimeUtils, xVar, recommenderPostPurchaseAnalyticsHelper, mAParkAppConfiguration, recommenderGetFacilityParkIDFromProductContentIdUseCase, recommenderThemer, provider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPostPurchaseCardsFactory m145get() {
        return newInstance((o) this.crashHelperProvider.get(), (a) this.appVersionUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get(), (RecommenderPostPurchaseAnalyticsHelper) this.postPurchaseAnalyticsHelperProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (RecommenderGetFacilityParkIDFromProductContentIdUseCase) this.getFacilityParkIDFromProductContentIdUseCaseProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), this.localizedTodayLabelProvider);
    }
}
