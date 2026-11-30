package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di;

import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartSharedModule_ProvideOrderTotalApiClientFactory implements e<OrderTotalApi> {
    private final j<OrderTotalApiImpl> implProvider;
    private final MobileOrderCartSharedModule module;

    private MobileOrderCartSharedModule_ProvideOrderTotalApiClientFactory(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<OrderTotalApiImpl> jVar) {
        this.module = mobileOrderCartSharedModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartSharedModule_ProvideOrderTotalApiClientFactory create(MobileOrderCartSharedModule mobileOrderCartSharedModule, j<OrderTotalApiImpl> jVar) {
        return new MobileOrderCartSharedModule_ProvideOrderTotalApiClientFactory(mobileOrderCartSharedModule, jVar);
    }

    public static OrderTotalApi provideOrderTotalApiClient(MobileOrderCartSharedModule mobileOrderCartSharedModule, OrderTotalApiImpl orderTotalApiImpl) {
        return (OrderTotalApi) i.e(mobileOrderCartSharedModule.provideOrderTotalApiClient(orderTotalApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderTotalApi m72get() {
        return provideOrderTotalApiClient(this.module, (OrderTotalApiImpl) this.implProvider.get());
    }
}
