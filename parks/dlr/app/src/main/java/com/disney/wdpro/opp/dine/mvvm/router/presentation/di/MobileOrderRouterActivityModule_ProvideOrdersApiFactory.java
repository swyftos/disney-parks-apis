package com.disney.wdpro.opp.dine.mvvm.router.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.router.data.api.GetOrdersApi;
import com.disney.wdpro.opp.dine.mvvm.router.data.api.GetOrdersApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderRouterActivityModule_ProvideOrdersApiFactory implements e<GetOrdersApi> {
    private final j<GetOrdersApiImpl> implProvider;
    private final MobileOrderRouterActivityModule module;

    private MobileOrderRouterActivityModule_ProvideOrdersApiFactory(MobileOrderRouterActivityModule mobileOrderRouterActivityModule, j<GetOrdersApiImpl> jVar) {
        this.module = mobileOrderRouterActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderRouterActivityModule_ProvideOrdersApiFactory create(MobileOrderRouterActivityModule mobileOrderRouterActivityModule, j<GetOrdersApiImpl> jVar) {
        return new MobileOrderRouterActivityModule_ProvideOrdersApiFactory(mobileOrderRouterActivityModule, jVar);
    }

    public static GetOrdersApi provideOrdersApi(MobileOrderRouterActivityModule mobileOrderRouterActivityModule, GetOrdersApiImpl getOrdersApiImpl) {
        return (GetOrdersApi) i.e(mobileOrderRouterActivityModule.provideOrdersApi(getOrdersApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetOrdersApi m321get() {
        return provideOrdersApi(this.module, (GetOrdersApiImpl) this.implProvider.get());
    }
}
