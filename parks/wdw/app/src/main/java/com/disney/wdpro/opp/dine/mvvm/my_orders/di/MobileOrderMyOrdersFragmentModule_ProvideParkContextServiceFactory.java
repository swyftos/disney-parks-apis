package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jm0.e;
import jm0.i;
import jm0.j;
import zp.c;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderMyOrdersFragmentModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final MobileOrderMyOrdersFragmentModule module;

    private MobileOrderMyOrdersFragmentModule_ProvideParkContextServiceFactory(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<ParkContextServiceImpl> jVar) {
        this.module = mobileOrderMyOrdersFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderMyOrdersFragmentModule_ProvideParkContextServiceFactory create(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, j<ParkContextServiceImpl> jVar) {
        return new MobileOrderMyOrdersFragmentModule_ProvideParkContextServiceFactory(mobileOrderMyOrdersFragmentModule, jVar);
    }

    public static c provideParkContextService(MobileOrderMyOrdersFragmentModule mobileOrderMyOrdersFragmentModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(mobileOrderMyOrdersFragmentModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
