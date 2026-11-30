package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideCancelBeingPreparedFoodPodOrderUseCaseFactory implements e<CancelBeingPreparedFoodPodOrderUseCase> {
    private final j<CancelBeingPreparedFoodPodOrderUseCaseImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideCancelBeingPreparedFoodPodOrderUseCaseFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<CancelBeingPreparedFoodPodOrderUseCaseImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideCancelBeingPreparedFoodPodOrderUseCaseFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<CancelBeingPreparedFoodPodOrderUseCaseImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideCancelBeingPreparedFoodPodOrderUseCaseFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static CancelBeingPreparedFoodPodOrderUseCase provideCancelBeingPreparedFoodPodOrderUseCase(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, CancelBeingPreparedFoodPodOrderUseCaseImpl cancelBeingPreparedFoodPodOrderUseCaseImpl) {
        return (CancelBeingPreparedFoodPodOrderUseCase) i.e(wasabiFoodPodOrderDetailModule.provideCancelBeingPreparedFoodPodOrderUseCase(cancelBeingPreparedFoodPodOrderUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelBeingPreparedFoodPodOrderUseCase m332get() {
        return provideCancelBeingPreparedFoodPodOrderUseCase(this.module, (CancelBeingPreparedFoodPodOrderUseCaseImpl) this.implProvider.get());
    }
}
