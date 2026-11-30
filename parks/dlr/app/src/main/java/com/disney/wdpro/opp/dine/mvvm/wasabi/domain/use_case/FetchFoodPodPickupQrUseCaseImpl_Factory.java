package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodPickupQrRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class FetchFoodPodPickupQrUseCaseImpl_Factory implements e<FetchFoodPodPickupQrUseCaseImpl> {
    private final j<FoodPodPickupQrRepository> repositoryProvider;

    private FetchFoodPodPickupQrUseCaseImpl_Factory(j<FoodPodPickupQrRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static FetchFoodPodPickupQrUseCaseImpl_Factory create(j<FoodPodPickupQrRepository> jVar) {
        return new FetchFoodPodPickupQrUseCaseImpl_Factory(jVar);
    }

    public static FetchFoodPodPickupQrUseCaseImpl newInstance(FoodPodPickupQrRepository foodPodPickupQrRepository) {
        return new FetchFoodPodPickupQrUseCaseImpl(foodPodPickupQrRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchFoodPodPickupQrUseCaseImpl m348get() {
        return newInstance((FoodPodPickupQrRepository) this.repositoryProvider.get());
    }
}
