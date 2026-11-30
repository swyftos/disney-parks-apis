package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCase;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideFetchFoodPodPickupQrUseCaseFactory implements e<FetchFoodPodPickupQrUseCase> {
    private final j<FetchFoodPodPickupQrUseCaseImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideFetchFoodPodPickupQrUseCaseFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<FetchFoodPodPickupQrUseCaseImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideFetchFoodPodPickupQrUseCaseFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<FetchFoodPodPickupQrUseCaseImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideFetchFoodPodPickupQrUseCaseFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static FetchFoodPodPickupQrUseCase provideFetchFoodPodPickupQrUseCase(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, FetchFoodPodPickupQrUseCaseImpl fetchFoodPodPickupQrUseCaseImpl) {
        return (FetchFoodPodPickupQrUseCase) i.e(wasabiFoodPodOrderDetailModule.provideFetchFoodPodPickupQrUseCase(fetchFoodPodPickupQrUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchFoodPodPickupQrUseCase m333get() {
        return provideFetchFoodPodPickupQrUseCase(this.module, (FetchFoodPodPickupQrUseCaseImpl) this.implProvider.get());
    }
}
