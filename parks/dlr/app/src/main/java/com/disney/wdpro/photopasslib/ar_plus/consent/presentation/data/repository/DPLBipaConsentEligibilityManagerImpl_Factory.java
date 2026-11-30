package com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.photopass.services.apiclient.ArPlusConsentEntitlementApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DPLBipaConsentEligibilityManagerImpl_Factory implements e<DPLBipaConsentEligibilityManagerImpl> {
    private final j<ArPlusConsentEntitlementApiClient> arPlusConsentEntitlementApiClientProvider;
    private final j<n> parkAppConfigurationProvider;

    private DPLBipaConsentEligibilityManagerImpl_Factory(j<ArPlusConsentEntitlementApiClient> jVar, j<n> jVar2) {
        this.arPlusConsentEntitlementApiClientProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static DPLBipaConsentEligibilityManagerImpl_Factory create(j<ArPlusConsentEntitlementApiClient> jVar, j<n> jVar2) {
        return new DPLBipaConsentEligibilityManagerImpl_Factory(jVar, jVar2);
    }

    public static DPLBipaConsentEligibilityManagerImpl newInstance(ArPlusConsentEntitlementApiClient arPlusConsentEntitlementApiClient, n nVar) {
        return new DPLBipaConsentEligibilityManagerImpl(arPlusConsentEntitlementApiClient, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DPLBipaConsentEligibilityManagerImpl m4get() {
        return newInstance((ArPlusConsentEntitlementApiClient) this.arPlusConsentEntitlementApiClientProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
