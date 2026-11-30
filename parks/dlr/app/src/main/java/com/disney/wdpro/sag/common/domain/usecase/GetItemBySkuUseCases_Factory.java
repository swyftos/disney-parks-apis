package com.disney.wdpro.sag.common.domain.usecase;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetItemBySkuUseCases_Factory implements e<GetItemBySkuUseCases> {
    private final j<DeleteSavedCartUseCase> deleteSavedCartProvider;
    private final j<GetSavedCartUseCase> getSavedCartProvider;
    private final j<IsTutorialAlreadySeenUseCase> isTutorialAlreadySeenProvider;

    private GetItemBySkuUseCases_Factory(j<GetSavedCartUseCase> jVar, j<DeleteSavedCartUseCase> jVar2, j<IsTutorialAlreadySeenUseCase> jVar3) {
        this.getSavedCartProvider = jVar;
        this.deleteSavedCartProvider = jVar2;
        this.isTutorialAlreadySeenProvider = jVar3;
    }

    public static GetItemBySkuUseCases_Factory create(j<GetSavedCartUseCase> jVar, j<DeleteSavedCartUseCase> jVar2, j<IsTutorialAlreadySeenUseCase> jVar3) {
        return new GetItemBySkuUseCases_Factory(jVar, jVar2, jVar3);
    }

    public static GetItemBySkuUseCases newInstance(GetSavedCartUseCase getSavedCartUseCase, DeleteSavedCartUseCase deleteSavedCartUseCase, IsTutorialAlreadySeenUseCase isTutorialAlreadySeenUseCase) {
        return new GetItemBySkuUseCases(getSavedCartUseCase, deleteSavedCartUseCase, isTutorialAlreadySeenUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetItemBySkuUseCases m153get() {
        return newInstance((GetSavedCartUseCase) this.getSavedCartProvider.get(), (DeleteSavedCartUseCase) this.deleteSavedCartProvider.get(), (IsTutorialAlreadySeenUseCase) this.isTutorialAlreadySeenProvider.get());
    }
}
