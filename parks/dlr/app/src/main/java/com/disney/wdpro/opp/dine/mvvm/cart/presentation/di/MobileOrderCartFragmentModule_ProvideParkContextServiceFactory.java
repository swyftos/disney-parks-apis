package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jp.c;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartFragmentModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final MobileOrderCartFragmentModule module;

    private MobileOrderCartFragmentModule_ProvideParkContextServiceFactory(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<ParkContextServiceImpl> jVar) {
        this.module = mobileOrderCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderCartFragmentModule_ProvideParkContextServiceFactory create(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, j<ParkContextServiceImpl> jVar) {
        return new MobileOrderCartFragmentModule_ProvideParkContextServiceFactory(mobileOrderCartFragmentModule, jVar);
    }

    public static c provideParkContextService(MobileOrderCartFragmentModule mobileOrderCartFragmentModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(mobileOrderCartFragmentModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
