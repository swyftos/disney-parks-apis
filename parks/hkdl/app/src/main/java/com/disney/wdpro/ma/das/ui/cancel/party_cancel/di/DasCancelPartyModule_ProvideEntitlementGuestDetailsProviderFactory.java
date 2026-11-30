package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.support.itinerary.cache.provider.MADefaultEntitlementGuestDetailsProvider;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyModule_ProvideEntitlementGuestDetailsProviderFactory implements e<MAEntitlementGuestDetailsProvider> {
    private final DasCancelPartyModule module;
    private final j<MADefaultEntitlementGuestDetailsProvider> providerProvider;

    private DasCancelPartyModule_ProvideEntitlementGuestDetailsProviderFactory(DasCancelPartyModule dasCancelPartyModule, j<MADefaultEntitlementGuestDetailsProvider> jVar) {
        this.module = dasCancelPartyModule;
        this.providerProvider = jVar;
    }

    public static DasCancelPartyModule_ProvideEntitlementGuestDetailsProviderFactory create(DasCancelPartyModule dasCancelPartyModule, j<MADefaultEntitlementGuestDetailsProvider> jVar) {
        return new DasCancelPartyModule_ProvideEntitlementGuestDetailsProviderFactory(dasCancelPartyModule, jVar);
    }

    public static MAEntitlementGuestDetailsProvider provideEntitlementGuestDetailsProvider(DasCancelPartyModule dasCancelPartyModule, MADefaultEntitlementGuestDetailsProvider mADefaultEntitlementGuestDetailsProvider) {
        return (MAEntitlementGuestDetailsProvider) i.e(dasCancelPartyModule.provideEntitlementGuestDetailsProvider(mADefaultEntitlementGuestDetailsProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAEntitlementGuestDetailsProvider m146get() {
        return provideEntitlementGuestDetailsProvider(this.module, (MADefaultEntitlementGuestDetailsProvider) this.providerProvider.get());
    }
}
