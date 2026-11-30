package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderHideRAUseCase_Factory implements e<RecommenderHideRAUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<RecommenderRAInteractionRepository> raInteractionsRepositoryProvider;

    private RecommenderHideRAUseCase_Factory(j<RecommenderRAInteractionRepository> jVar, j<AuthenticationManager> jVar2) {
        this.raInteractionsRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static RecommenderHideRAUseCase_Factory create(j<RecommenderRAInteractionRepository> jVar, j<AuthenticationManager> jVar2) {
        return new RecommenderHideRAUseCase_Factory(jVar, jVar2);
    }

    public static RecommenderHideRAUseCase newInstance(RecommenderRAInteractionRepository recommenderRAInteractionRepository, AuthenticationManager authenticationManager) {
        return new RecommenderHideRAUseCase(recommenderRAInteractionRepository, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderHideRAUseCase m307get() {
        return newInstance((RecommenderRAInteractionRepository) this.raInteractionsRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
