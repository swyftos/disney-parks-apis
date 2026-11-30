package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository;

import com.disney.wdpro.opp.dine.mvvm.wasabi.data.api.IssuePickupMaterialApi;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class FoodPodPickupQrRepositoryImpl_Factory implements e<FoodPodPickupQrRepositoryImpl> {
    private final j<IssuePickupMaterialApi> apiProvider;

    private FoodPodPickupQrRepositoryImpl_Factory(j<IssuePickupMaterialApi> jVar) {
        this.apiProvider = jVar;
    }

    public static FoodPodPickupQrRepositoryImpl_Factory create(j<IssuePickupMaterialApi> jVar) {
        return new FoodPodPickupQrRepositoryImpl_Factory(jVar);
    }

    public static FoodPodPickupQrRepositoryImpl newInstance(IssuePickupMaterialApi issuePickupMaterialApi) {
        return new FoodPodPickupQrRepositoryImpl(issuePickupMaterialApi);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FoodPodPickupQrRepositoryImpl m343get() {
        return newInstance((IssuePickupMaterialApi) this.apiProvider.get());
    }
}
