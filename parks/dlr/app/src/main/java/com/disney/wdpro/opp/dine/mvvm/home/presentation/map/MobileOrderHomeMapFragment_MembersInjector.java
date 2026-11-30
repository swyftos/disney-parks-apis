package com.disney.wdpro.opp.dine.mvvm.home.presentation.map;

import com.disney.wdpro.facilityui.viewmodels.c2;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeMapFragment_MembersInjector implements sk0.b<MobileOrderHomeMapFragment> {
    private final tk0.j<com.disney.wdpro.fnb.commons.k<c2>> viewModelFactoryGenericMapProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeMapFragment_MembersInjector(tk0.j<com.disney.wdpro.fnb.commons.k<c2>> jVar, tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel>> jVar2) {
        this.viewModelFactoryGenericMapProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
    }

    public static sk0.b<MobileOrderHomeMapFragment> create(tk0.j<com.disney.wdpro.fnb.commons.k<c2>> jVar, tk0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel>> jVar2) {
        return new MobileOrderHomeMapFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectViewModelFactory(MobileOrderHomeMapFragment mobileOrderHomeMapFragment, com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel> kVar) {
        mobileOrderHomeMapFragment.viewModelFactory = kVar;
    }

    public static void injectViewModelFactoryGenericMap(MobileOrderHomeMapFragment mobileOrderHomeMapFragment, com.disney.wdpro.fnb.commons.k<c2> kVar) {
        mobileOrderHomeMapFragment.viewModelFactoryGenericMap = kVar;
    }

    public void injectMembers(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        injectViewModelFactoryGenericMap(mobileOrderHomeMapFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryGenericMapProvider.get());
        injectViewModelFactory(mobileOrderHomeMapFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
