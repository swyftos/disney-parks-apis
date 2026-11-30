package com.disney.wdpro.ma.das.domain.repositories.eligibility;

import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasUserEligibilityRepositoryImpl_Factory implements e<DasUserEligibilityRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<n> crashHelperProvider;
    private final j<nx.b> guestSwidProvider;
    private final j<FdsUserEligibilityCache> userEligibilityCacheProvider;

    private DasUserEligibilityRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<nx.b> jVar2, j<FdsUserEligibilityCache> jVar3, j<n> jVar4) {
        this.apiClientProvider = jVar;
        this.guestSwidProvider = jVar2;
        this.userEligibilityCacheProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static DasUserEligibilityRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<nx.b> jVar2, j<FdsUserEligibilityCache> jVar3, j<n> jVar4) {
        return new DasUserEligibilityRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasUserEligibilityRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, nx.b bVar, FdsUserEligibilityCache fdsUserEligibilityCache, n nVar) {
        return new DasUserEligibilityRepositoryImpl(dasVasApiClient, bVar, fdsUserEligibilityCache, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasUserEligibilityRepositoryImpl m19get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (nx.b) this.guestSwidProvider.get(), (FdsUserEligibilityCache) this.userEligibilityCacheProvider.get(), (n) this.crashHelperProvider.get());
    }
}
