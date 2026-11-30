package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodOrderStatusRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class CancelBeingPreparedFoodPodOrderUseCaseImpl_Factory implements e<CancelBeingPreparedFoodPodOrderUseCaseImpl> {
    private final j<FoodPodOrderStatusRepository> repositoryProvider;

    private CancelBeingPreparedFoodPodOrderUseCaseImpl_Factory(j<FoodPodOrderStatusRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static CancelBeingPreparedFoodPodOrderUseCaseImpl_Factory create(j<FoodPodOrderStatusRepository> jVar) {
        return new CancelBeingPreparedFoodPodOrderUseCaseImpl_Factory(jVar);
    }

    public static CancelBeingPreparedFoodPodOrderUseCaseImpl newInstance(FoodPodOrderStatusRepository foodPodOrderStatusRepository) {
        return new CancelBeingPreparedFoodPodOrderUseCaseImpl(foodPodOrderStatusRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelBeingPreparedFoodPodOrderUseCaseImpl m346get() {
        return newInstance((FoodPodOrderStatusRepository) this.repositoryProvider.get());
    }
}
