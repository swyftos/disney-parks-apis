package com.disney.wdpro.opp.dine.mvvm.home.presentation.map;

import com.disney.wdpro.facilityui.viewmodels.c2;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeMapFragment_MembersInjector implements im0.b<MobileOrderHomeMapFragment> {
    private final jm0.j<com.disney.wdpro.fnb.commons.k<c2>> viewModelFactoryGenericMapProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeMapFragment_MembersInjector(jm0.j<com.disney.wdpro.fnb.commons.k<c2>> jVar, jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel>> jVar2) {
        this.viewModelFactoryGenericMapProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
    }

    public static im0.b<MobileOrderHomeMapFragment> create(jm0.j<com.disney.wdpro.fnb.commons.k<c2>> jVar, jm0.j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel>> jVar2) {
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
