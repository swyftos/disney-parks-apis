package com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.photopass.services.apiclient.arplus.ARPlusBipaConsentApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusBipaConsentManagerImpl_Factory implements e<ARPlusBipaConsentManagerImpl> {
    private final j<ARPlusBipaConsentApiClient> apiClientProvider;
    private final j<n> parkAppConfigurationProvider;

    private ARPlusBipaConsentManagerImpl_Factory(j<ARPlusBipaConsentApiClient> jVar, j<n> jVar2) {
        this.apiClientProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static ARPlusBipaConsentManagerImpl_Factory create(j<ARPlusBipaConsentApiClient> jVar, j<n> jVar2) {
        return new ARPlusBipaConsentManagerImpl_Factory(jVar, jVar2);
    }

    public static ARPlusBipaConsentManagerImpl newInstance(ARPlusBipaConsentApiClient aRPlusBipaConsentApiClient, n nVar) {
        return new ARPlusBipaConsentManagerImpl(aRPlusBipaConsentApiClient, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusBipaConsentManagerImpl m3get() {
        return newInstance((ARPlusBipaConsentApiClient) this.apiClientProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
