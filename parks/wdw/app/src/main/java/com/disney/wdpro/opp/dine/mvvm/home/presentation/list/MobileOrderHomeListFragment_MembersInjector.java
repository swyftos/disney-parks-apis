package com.disney.wdpro.opp.dine.mvvm.home.presentation.list;

import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeListFragment_MembersInjector implements im0.b<MobileOrderHomeListFragment> {
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.j> mapStatusProvider;
    private final jm0.j<OrderPlatformInitializer> orderPlatformInitializerProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeListFragment_MembersInjector(jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel>> jVar, jm0.j<OrderPlatformInitializer> jVar2, jm0.j<com.disney.wdpro.facilityui.maps.provider.j> jVar3) {
        this.viewModelFactoryProvider = jVar;
        this.orderPlatformInitializerProvider = jVar2;
        this.mapStatusProvider = jVar3;
    }

    public static im0.b<MobileOrderHomeListFragment> create(jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel>> jVar, jm0.j<OrderPlatformInitializer> jVar2, jm0.j<com.disney.wdpro.facilityui.maps.provider.j> jVar3) {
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
