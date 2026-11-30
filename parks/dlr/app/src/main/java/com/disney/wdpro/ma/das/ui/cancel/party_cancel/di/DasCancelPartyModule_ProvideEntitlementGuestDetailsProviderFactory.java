package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.support.itinerary.cache.provider.MADefaultEntitlementGuestDetailsProvider;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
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
    public MAEntitlementGuestDetailsProvider m108get() {
        return provideEntitlementGuestDetailsProvider(this.module, (MADefaultEntitlementGuestDetailsProvider) this.providerProvider.get());
    }
}
