package com.disney.wdpro.recommender.domain.usecases;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderMapGuestsToAvatarListUseCase_Factory implements e<RecommenderMapGuestsToAvatarListUseCase> {
    private final j<RecommenderFilterGuestsFromGuestIdsUseCase> filterGuestsFromGuestIdsUseCaseProvider;

    private RecommenderMapGuestsToAvatarListUseCase_Factory(j<RecommenderFilterGuestsFromGuestIdsUseCase> jVar) {
        this.filterGuestsFromGuestIdsUseCaseProvider = jVar;
    }

    public static RecommenderMapGuestsToAvatarListUseCase_Factory create(j<RecommenderFilterGuestsFromGuestIdsUseCase> jVar) {
        return new RecommenderMapGuestsToAvatarListUseCase_Factory(jVar);
    }

    public static RecommenderMapGuestsToAvatarListUseCase newInstance(RecommenderFilterGuestsFromGuestIdsUseCase recommenderFilterGuestsFromGuestIdsUseCase) {
        return new RecommenderMapGuestsToAvatarListUseCase(recommenderFilterGuestsFromGuestIdsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMapGuestsToAvatarListUseCase m314get() {
        return newInstance((RecommenderFilterGuestsFromGuestIdsUseCase) this.filterGuestsFromGuestIdsUseCaseProvider.get());
    }
}
