package com.disney.wdpro.opp.dine.mvvm.product.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jp.c;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderProductModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final MobileOrderProductModule module;

    private MobileOrderProductModule_ProvideParkContextServiceFactory(MobileOrderProductModule mobileOrderProductModule, j<ParkContextServiceImpl> jVar) {
        this.module = mobileOrderProductModule;
        this.implProvider = jVar;
    }

    public static MobileOrderProductModule_ProvideParkContextServiceFactory create(MobileOrderProductModule mobileOrderProductModule, j<ParkContextServiceImpl> jVar) {
        return new MobileOrderProductModule_ProvideParkContextServiceFactory(mobileOrderProductModule, jVar);
    }

    public static c provideParkContextService(MobileOrderProductModule mobileOrderProductModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(mobileOrderProductModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
