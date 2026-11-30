package com.disney.wdpro.ma.das.domain.repositories.party_selection;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasGuestEligibilityRepositoryImpl_Factory implements e<DasGuestEligibilityRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<DasVasApiClient> dasVasApiClientProvider;

    private DasGuestEligibilityRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<o> jVar2) {
        this.dasVasApiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static DasGuestEligibilityRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<o> jVar2) {
        return new DasGuestEligibilityRepositoryImpl_Factory(jVar, jVar2);
    }

    public static DasGuestEligibilityRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, o oVar) {
        return new DasGuestEligibilityRepositoryImpl(dasVasApiClient, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestEligibilityRepositoryImpl m280get() {
        return newInstance((DasVasApiClient) this.dasVasApiClientProvider.get(), (o) this.crashHelperProvider.get());
    }
}
