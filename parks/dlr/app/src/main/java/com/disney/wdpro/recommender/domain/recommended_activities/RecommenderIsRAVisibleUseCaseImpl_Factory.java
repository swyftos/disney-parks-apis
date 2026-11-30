package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderMaxRACardDisplayImpressionsConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderIsRAVisibleUseCaseImpl_Factory implements e<RecommenderIsRAVisibleUseCaseImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<RecommenderMaxRACardDisplayImpressionsConfig> maxRACardDisplayImpressionsDataProvider;
    private final j<RecommenderRAInteractionRepository> raInteractionRepositoryProvider;

    private RecommenderIsRAVisibleUseCaseImpl_Factory(j<RecommenderRAInteractionRepository> jVar, j<f> jVar2, j<RecommenderMaxRACardDisplayImpressionsConfig> jVar3, j<o> jVar4) {
        this.raInteractionRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.maxRACardDisplayImpressionsDataProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static RecommenderIsRAVisibleUseCaseImpl_Factory create(j<RecommenderRAInteractionRepository> jVar, j<f> jVar2, j<RecommenderMaxRACardDisplayImpressionsConfig> jVar3, j<o> jVar4) {
        return new RecommenderIsRAVisibleUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderIsRAVisibleUseCaseImpl newInstance(RecommenderRAInteractionRepository recommenderRAInteractionRepository, f fVar, RecommenderMaxRACardDisplayImpressionsConfig recommenderMaxRACardDisplayImpressionsConfig, o oVar) {
        return new RecommenderIsRAVisibleUseCaseImpl(recommenderRAInteractionRepository, fVar, recommenderMaxRACardDisplayImpressionsConfig, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderIsRAVisibleUseCaseImpl m308get() {
        return newInstance((RecommenderRAInteractionRepository) this.raInteractionRepositoryProvider.get(), (f) this.authenticationManagerProvider.get(), (RecommenderMaxRACardDisplayImpressionsConfig) this.maxRACardDisplayImpressionsDataProvider.get(), (o) this.crashHelperProvider.get());
    }
}
