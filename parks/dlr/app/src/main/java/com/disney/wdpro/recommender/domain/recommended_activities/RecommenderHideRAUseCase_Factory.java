package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderHideRAUseCase_Factory implements e<RecommenderHideRAUseCase> {
    private final j<f> authenticationManagerProvider;
    private final j<RecommenderRAInteractionRepository> raInteractionsRepositoryProvider;

    private RecommenderHideRAUseCase_Factory(j<RecommenderRAInteractionRepository> jVar, j<f> jVar2) {
        this.raInteractionsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static RecommenderHideRAUseCase_Factory create(j<RecommenderRAInteractionRepository> jVar, j<f> jVar2) {
        return new RecommenderHideRAUseCase_Factory(jVar, jVar2);
    }

    public static RecommenderHideRAUseCase newInstance(RecommenderRAInteractionRepository recommenderRAInteractionRepository, f fVar) {
        return new RecommenderHideRAUseCase(recommenderRAInteractionRepository, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderHideRAUseCase m307get() {
        return newInstance((RecommenderRAInteractionRepository) this.raInteractionsRepositoryProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
