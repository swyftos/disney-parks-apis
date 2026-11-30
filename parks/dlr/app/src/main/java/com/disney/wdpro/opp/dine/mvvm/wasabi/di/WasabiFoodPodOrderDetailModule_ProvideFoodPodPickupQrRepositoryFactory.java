package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodPickupQrRepository;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodPickupQrRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideFoodPodPickupQrRepositoryFactory implements e<FoodPodPickupQrRepository> {
    private final j<FoodPodPickupQrRepositoryImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideFoodPodPickupQrRepositoryFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<FoodPodPickupQrRepositoryImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideFoodPodPickupQrRepositoryFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<FoodPodPickupQrRepositoryImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideFoodPodPickupQrRepositoryFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static FoodPodPickupQrRepository provideFoodPodPickupQrRepository(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, FoodPodPickupQrRepositoryImpl foodPodPickupQrRepositoryImpl) {
        return (FoodPodPickupQrRepository) i.e(wasabiFoodPodOrderDetailModule.provideFoodPodPickupQrRepository(foodPodPickupQrRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FoodPodPickupQrRepository m335get() {
        return provideFoodPodPickupQrRepository(this.module, (FoodPodPickupQrRepositoryImpl) this.implProvider.get());
    }
}
