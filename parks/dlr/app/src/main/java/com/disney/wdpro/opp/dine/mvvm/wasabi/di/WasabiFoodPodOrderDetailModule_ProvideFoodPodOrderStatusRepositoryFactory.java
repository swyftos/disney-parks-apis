package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodOrderStatusRepository;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodOrderStatusRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideFoodPodOrderStatusRepositoryFactory implements e<FoodPodOrderStatusRepository> {
    private final j<FoodPodOrderStatusRepositoryImpl> implProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideFoodPodOrderStatusRepositoryFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<FoodPodOrderStatusRepositoryImpl> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.implProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideFoodPodOrderStatusRepositoryFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<FoodPodOrderStatusRepositoryImpl> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideFoodPodOrderStatusRepositoryFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static FoodPodOrderStatusRepository provideFoodPodOrderStatusRepository(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, FoodPodOrderStatusRepositoryImpl foodPodOrderStatusRepositoryImpl) {
        return (FoodPodOrderStatusRepository) i.e(wasabiFoodPodOrderDetailModule.provideFoodPodOrderStatusRepository(foodPodOrderStatusRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FoodPodOrderStatusRepository m334get() {
        return provideFoodPodOrderStatusRepository(this.module, (FoodPodOrderStatusRepositoryImpl) this.implProvider.get());
    }
}
