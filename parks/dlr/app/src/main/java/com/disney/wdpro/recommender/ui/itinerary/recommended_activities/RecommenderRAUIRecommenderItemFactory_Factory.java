package com.disney.wdpro.recommender.ui.itinerary.recommended_activities;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.usecase.GetEnabledRecommendedActivityCardsUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderRAUIRecommenderItemFactory_Factory implements e<RecommenderRAUIRecommenderItemFactory> {
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<GetEnabledRecommendedActivityCardsUseCase> enabledRACardsUseCaseProvider;
    private final j<RecommenderRACardAnalyticsHelper> recommenderRACardAnalyticsHelperProvider;
    private final j<x> timeProvider;

    private RecommenderRAUIRecommenderItemFactory_Factory(j<DateTimeUtils> jVar, j<x> jVar2, j<GetEnabledRecommendedActivityCardsUseCase> jVar3, j<o> jVar4, j<RecommenderRACardAnalyticsHelper> jVar5) {
        this.dateTimeUtilsProvider = jVar;
        this.timeProvider = jVar2;
        this.enabledRACardsUseCaseProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.recommenderRACardAnalyticsHelperProvider = jVar5;
    }

    public static RecommenderRAUIRecommenderItemFactory_Factory create(j<DateTimeUtils> jVar, j<x> jVar2, j<GetEnabledRecommendedActivityCardsUseCase> jVar3, j<o> jVar4, j<RecommenderRACardAnalyticsHelper> jVar5) {
        return new RecommenderRAUIRecommenderItemFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RecommenderRAUIRecommenderItemFactory newInstance(DateTimeUtils dateTimeUtils, x xVar, GetEnabledRecommendedActivityCardsUseCase getEnabledRecommendedActivityCardsUseCase, o oVar, RecommenderRACardAnalyticsHelper recommenderRACardAnalyticsHelper) {
        return new RecommenderRAUIRecommenderItemFactory(dateTimeUtils, xVar, getEnabledRecommendedActivityCardsUseCase, oVar, recommenderRACardAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderRAUIRecommenderItemFactory m72get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get(), (GetEnabledRecommendedActivityCardsUseCase) this.enabledRACardsUseCaseProvider.get(), (o) this.crashHelperProvider.get(), (RecommenderRACardAnalyticsHelper) this.recommenderRACardAnalyticsHelperProvider.get());
    }
}
