package com.disney.wdpro.ma.das.domain.repositories.party_selection;

import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasGuestEligibilityRepositoryImpl_Factory implements e<DasGuestEligibilityRepositoryImpl> {
    private final j<n> crashHelperProvider;
    private final j<DasVasApiClient> dasVasApiClientProvider;

    private DasGuestEligibilityRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<n> jVar2) {
        this.dasVasApiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static DasGuestEligibilityRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<n> jVar2) {
        return new DasGuestEligibilityRepositoryImpl_Factory(jVar, jVar2);
    }

    public static DasGuestEligibilityRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, n nVar) {
        return new DasGuestEligibilityRepositoryImpl(dasVasApiClient, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestEligibilityRepositoryImpl m34get() {
        return newInstance((DasVasApiClient) this.dasVasApiClientProvider.get(), (n) this.crashHelperProvider.get());
    }
}
