package com.disney.wdpro.opp.dine.mvvm.router.domain.repository;

import com.disney.wdpro.opp.dine.mvvm.router.data.api.GetOrdersApi;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderRouterRepositoryImpl_Factory implements e<MobileOrderRouterRepositoryImpl> {
    private final j<GetOrdersApi> ordersApiProvider;

    private MobileOrderRouterRepositoryImpl_Factory(j<GetOrdersApi> jVar) {
        this.ordersApiProvider = jVar;
    }

    public static MobileOrderRouterRepositoryImpl_Factory create(j<GetOrdersApi> jVar) {
        return new MobileOrderRouterRepositoryImpl_Factory(jVar);
    }

    public static MobileOrderRouterRepositoryImpl newInstance(GetOrdersApi getOrdersApi) {
        return new MobileOrderRouterRepositoryImpl(getOrdersApi);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderRouterRepositoryImpl m314get() {
        return newInstance((GetOrdersApi) this.ordersApiProvider.get());
    }
}
