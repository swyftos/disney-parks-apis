package com.disney.wdpro.opp.dine.mvvm.home.presentation.list;

import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeListFragment_MembersInjector implements sk0.b<MobileOrderHomeListFragment> {
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.j> mapStatusProvider;
    private final tk0.j<OrderPlatformInitializer> orderPlatformInitializerProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeListFragment_MembersInjector(tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel>> jVar, tk0.j<OrderPlatformInitializer> jVar2, tk0.j<com.disney.wdpro.facilityui.maps.provider.j> jVar3) {
        this.viewModelFactoryProvider = jVar;
        this.orderPlatformInitializerProvider = jVar2;
        this.mapStatusProvider = jVar3;
    }

    public static sk0.b<MobileOrderHomeListFragment> create(tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel>> jVar, tk0.j<OrderPlatformInitializer> jVar2, tk0.j<com.disney.wdpro.facilityui.maps.provider.j> jVar3) {
        return new MobileOrderHomeListFragment_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectMapStatus(MobileOrderHomeListFragment mobileOrderHomeListFragment, com.disney.wdpro.facilityui.maps.provider.j jVar) {
        mobileOrderHomeListFragment.mapStatus = jVar;
    }

    public static void injectOrderPlatformInitializer(MobileOrderHomeListFragment mobileOrderHomeListFragment, OrderPlatformInitializer orderPlatformInitializer) {
        mobileOrderHomeListFragment.orderPlatformInitializer = orderPlatformInitializer;
    }

    public static void injectViewModelFactory(MobileOrderHomeListFragment mobileOrderHomeListFragment, com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel> kVar) {
        mobileOrderHomeListFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderHomeListFragment mobileOrderHomeListFragment) {
        injectViewModelFactory(mobileOrderHomeListFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
        injectOrderPlatformInitializer(mobileOrderHomeListFragment, (OrderPlatformInitializer) this.orderPlatformInitializerProvider.get());
        injectMapStatus(mobileOrderHomeListFragment, (com.disney.wdpro.facilityui.maps.provider.j) this.mapStatusProvider.get());
    }
}
