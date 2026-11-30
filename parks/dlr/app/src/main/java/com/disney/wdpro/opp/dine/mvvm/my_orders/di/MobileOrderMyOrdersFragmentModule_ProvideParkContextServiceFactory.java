package com.disney.wdpro.opp.dine.mvvm.my_orders.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jp.c;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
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
