package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository;

import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.MutateOrderStatusApi;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class FoodPodOrderStatusRepositoryImpl_Factory implements e<FoodPodOrderStatusRepositoryImpl> {
    private final j<MutateOrderStatusApi> apiProvider;

    private FoodPodOrderStatusRepositoryImpl_Factory(j<MutateOrderStatusApi> jVar) {
        this.apiProvider = jVar;
    }

    public static FoodPodOrderStatusRepositoryImpl_Factory create(j<MutateOrderStatusApi> jVar) {
        return new FoodPodOrderStatusRepositoryImpl_Factory(jVar);
    }

    public static FoodPodOrderStatusRepositoryImpl newInstance(MutateOrderStatusApi mutateOrderStatusApi) {
        return new FoodPodOrderStatusRepositoryImpl(mutateOrderStatusApi);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FoodPodOrderStatusRepositoryImpl m342get() {
        return newInstance((MutateOrderStatusApi) this.apiProvider.get());
    }
}
