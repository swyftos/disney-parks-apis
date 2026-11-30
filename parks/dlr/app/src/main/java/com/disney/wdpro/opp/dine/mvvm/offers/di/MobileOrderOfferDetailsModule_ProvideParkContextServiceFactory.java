package com.disney.wdpro.opp.dine.mvvm.offers.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jp.c;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderOfferDetailsModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final MobileOrderOfferDetailsModule module;

    private MobileOrderOfferDetailsModule_ProvideParkContextServiceFactory(MobileOrderOfferDetailsModule mobileOrderOfferDetailsModule, j<ParkContextServiceImpl> jVar) {
        this.module = mobileOrderOfferDetailsModule;
        this.implProvider = jVar;
    }

    public static MobileOrderOfferDetailsModule_ProvideParkContextServiceFactory create(MobileOrderOfferDetailsModule mobileOrderOfferDetailsModule, j<ParkContextServiceImpl> jVar) {
        return new MobileOrderOfferDetailsModule_ProvideParkContextServiceFactory(mobileOrderOfferDetailsModule, jVar);
    }

    public static c provideParkContextService(MobileOrderOfferDetailsModule mobileOrderOfferDetailsModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(mobileOrderOfferDetailsModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
