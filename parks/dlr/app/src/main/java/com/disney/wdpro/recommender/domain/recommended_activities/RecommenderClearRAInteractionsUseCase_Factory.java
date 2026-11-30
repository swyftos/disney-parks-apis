package com.disney.wdpro.recommender.domain.recommended_activities;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderClearRAInteractionsUseCase_Factory implements e<RecommenderClearRAInteractionsUseCase> {
    private final j<RecommenderRAInteractionRepository> raInteractionsRepositoryProvider;

    private RecommenderClearRAInteractionsUseCase_Factory(j<RecommenderRAInteractionRepository> jVar) {
        this.raInteractionsRepositoryProvider = jVar;
    }

    public static RecommenderClearRAInteractionsUseCase_Factory create(j<RecommenderRAInteractionRepository> jVar) {
        return new RecommenderClearRAInteractionsUseCase_Factory(jVar);
    }

    public static RecommenderClearRAInteractionsUseCase newInstance(RecommenderRAInteractionRepository recommenderRAInteractionRepository) {
        return new RecommenderClearRAInteractionsUseCase(recommenderRAInteractionRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderClearRAInteractionsUseCase m306get() {
        return newInstance((RecommenderRAInteractionRepository) this.raInteractionsRepositoryProvider.get());
    }
}
