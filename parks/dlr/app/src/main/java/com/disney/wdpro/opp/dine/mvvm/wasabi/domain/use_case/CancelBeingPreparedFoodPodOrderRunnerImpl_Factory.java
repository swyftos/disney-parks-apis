package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class CancelBeingPreparedFoodPodOrderRunnerImpl_Factory implements e<CancelBeingPreparedFoodPodOrderRunnerImpl> {
    private final j<b> dispatcherProvider;
    private final j<CancelBeingPreparedFoodPodOrderUseCase> useCaseProvider;

    private CancelBeingPreparedFoodPodOrderRunnerImpl_Factory(j<CancelBeingPreparedFoodPodOrderUseCase> jVar, j<b> jVar2) {
        this.useCaseProvider = jVar;
        this.dispatcherProvider = jVar2;
    }

    public static CancelBeingPreparedFoodPodOrderRunnerImpl_Factory create(j<CancelBeingPreparedFoodPodOrderUseCase> jVar, j<b> jVar2) {
        return new CancelBeingPreparedFoodPodOrderRunnerImpl_Factory(jVar, jVar2);
    }

    public static CancelBeingPreparedFoodPodOrderRunnerImpl newInstance(CancelBeingPreparedFoodPodOrderUseCase cancelBeingPreparedFoodPodOrderUseCase, b bVar) {
        return new CancelBeingPreparedFoodPodOrderRunnerImpl(cancelBeingPreparedFoodPodOrderUseCase, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelBeingPreparedFoodPodOrderRunnerImpl m344get() {
        return newInstance((CancelBeingPreparedFoodPodOrderUseCase) this.useCaseProvider.get(), (b) this.dispatcherProvider.get());
    }
}
