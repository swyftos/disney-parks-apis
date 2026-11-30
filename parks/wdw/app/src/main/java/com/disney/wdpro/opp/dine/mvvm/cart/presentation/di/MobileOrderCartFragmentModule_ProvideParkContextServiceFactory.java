package com.disney.wdpro.opp.dine.mvvm.cart.presentation.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jm0.e;
import jm0.i;
import jm0.j;
import zp.c;

/* JADX INFO: loaded from: classes15.dex */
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
