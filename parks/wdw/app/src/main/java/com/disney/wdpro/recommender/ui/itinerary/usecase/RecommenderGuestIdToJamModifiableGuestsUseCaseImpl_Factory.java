package com.disney.wdpro.recommender.ui.itinerary.usecase;

import com.disney.wdpro.recommender.domain.usecases.RecommenderFilterGuestsFromGuestIdsUseCase;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class RecommenderGuestIdToJamModifiableGuestsUseCaseImpl_Factory implements e<RecommenderGuestIdToJamModifiableGuestsUseCaseImpl> {
    private final j<RecommenderFilterGuestsFromGuestIdsUseCase> filterGuestsFromGuestIdsUseCaseProvider;

    private RecommenderGuestIdToJamModifiableGuestsUseCaseImpl_Factory(j<RecommenderFilterGuestsFromGuestIdsUseCase> jVar) {
        this.filterGuestsFromGuestIdsUseCaseProvider = jVar;
    }

    public static RecommenderGuestIdToJamModifiableGuestsUseCaseImpl_Factory create(j<RecommenderFilterGuestsFromGuestIdsUseCase> jVar) {
        return new RecommenderGuestIdToJamModifiableGuestsUseCaseImpl_Factory(jVar);
    }

    public static RecommenderGuestIdToJamModifiableGuestsUseCaseImpl newInstance(RecommenderFilterGuestsFromGuestIdsUseCase recommenderFilterGuestsFromGuestIdsUseCase) {
        return new RecommenderGuestIdToJamModifiableGuestsUseCaseImpl(recommenderFilterGuestsFromGuestIdsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGuestIdToJamModifiableGuestsUseCaseImpl m76get() {
        return newInstance((RecommenderFilterGuestsFromGuestIdsUseCase) this.filterGuestsFromGuestIdsUseCaseProvider.get());
    }
}
