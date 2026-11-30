package com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer;

import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.passes.RecommenderPostPurchaseAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.passes.RecommenderPrePurchaseAnalyticsHelper;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieOfferCardDataModelImpl_MembersInjector implements b<RecommenderGenieOfferCardDataModelImpl> {
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<RecommenderPostPurchaseAnalyticsHelper> postPurchaseAnalyticsHelperProvider;
    private final j<RecommenderPrePurchaseAnalyticsHelper> prePurchaseAnalyticsHelperProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private RecommenderGenieOfferCardDataModelImpl_MembersInjector(j<AnalyticsUtils> jVar, j<RecommenderThemer> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<RecommenderPostPurchaseAnalyticsHelper> jVar4, j<RecommenderPrePurchaseAnalyticsHelper> jVar5) {
        this.analyticsUtilsProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.postPurchaseAnalyticsHelperProvider = jVar4;
        this.prePurchaseAnalyticsHelperProvider = jVar5;
    }

    public static b<RecommenderGenieOfferCardDataModelImpl> create(j<AnalyticsUtils> jVar, j<RecommenderThemer> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<RecommenderPostPurchaseAnalyticsHelper> jVar4, j<RecommenderPrePurchaseAnalyticsHelper> jVar5) {
        return new RecommenderGenieOfferCardDataModelImpl_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectAnalyticsUtils(RecommenderGenieOfferCardDataModelImpl recommenderGenieOfferCardDataModelImpl, AnalyticsUtils analyticsUtils) {
        recommenderGenieOfferCardDataModelImpl.analyticsUtils = analyticsUtils;
    }

    public static void injectAppVersionUtils(RecommenderGenieOfferCardDataModelImpl recommenderGenieOfferCardDataModelImpl, com.disney.wdpro.commons.utils.a aVar) {
        recommenderGenieOfferCardDataModelImpl.appVersionUtils = aVar;
    }

    public static void injectPostPurchaseAnalyticsHelper(RecommenderGenieOfferCardDataModelImpl recommenderGenieOfferCardDataModelImpl, RecommenderPostPurchaseAnalyticsHelper recommenderPostPurchaseAnalyticsHelper) {
        recommenderGenieOfferCardDataModelImpl.postPurchaseAnalyticsHelper = recommenderPostPurchaseAnalyticsHelper;
    }

    public static void injectPrePurchaseAnalyticsHelper(RecommenderGenieOfferCardDataModelImpl recommenderGenieOfferCardDataModelImpl, RecommenderPrePurchaseAnalyticsHelper recommenderPrePurchaseAnalyticsHelper) {
        recommenderGenieOfferCardDataModelImpl.prePurchaseAnalyticsHelper = recommenderPrePurchaseAnalyticsHelper;
    }

    public static void injectRecommenderThemer(RecommenderGenieOfferCardDataModelImpl recommenderGenieOfferCardDataModelImpl, RecommenderThemer recommenderThemer) {
        recommenderGenieOfferCardDataModelImpl.recommenderThemer = recommenderThemer;
    }

    public void injectMembers(RecommenderGenieOfferCardDataModelImpl recommenderGenieOfferCardDataModelImpl) {
        injectAnalyticsUtils(recommenderGenieOfferCardDataModelImpl, (AnalyticsUtils) this.analyticsUtilsProvider.get());
        injectRecommenderThemer(recommenderGenieOfferCardDataModelImpl, (RecommenderThemer) this.recommenderThemerProvider.get());
        injectAppVersionUtils(recommenderGenieOfferCardDataModelImpl, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectPostPurchaseAnalyticsHelper(recommenderGenieOfferCardDataModelImpl, (RecommenderPostPurchaseAnalyticsHelper) this.postPurchaseAnalyticsHelperProvider.get());
        injectPrePurchaseAnalyticsHelper(recommenderGenieOfferCardDataModelImpl, (RecommenderPrePurchaseAnalyticsHelper) this.prePurchaseAnalyticsHelperProvider.get());
    }
}
