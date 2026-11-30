package com.disney.wdpro.ma.das.domain.repositories.eligibility;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasUserEligibilityRepositoryImpl_Factory implements e<DasUserEligibilityRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<o> crashHelperProvider;
    private final j<DisneyMagicAccessAuthProvider> guestSwidProvider;
    private final j<FdsUserEligibilityCache> userEligibilityCacheProvider;

    private DasUserEligibilityRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<DisneyMagicAccessAuthProvider> jVar2, j<FdsUserEligibilityCache> jVar3, j<o> jVar4) {
        this.apiClientProvider = jVar;
        this.guestSwidProvider = jVar2;
        this.userEligibilityCacheProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static DasUserEligibilityRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<DisneyMagicAccessAuthProvider> jVar2, j<FdsUserEligibilityCache> jVar3, j<o> jVar4) {
        return new DasUserEligibilityRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasUserEligibilityRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, FdsUserEligibilityCache fdsUserEligibilityCache, o oVar) {
        return new DasUserEligibilityRepositoryImpl(dasVasApiClient, disneyMagicAccessAuthProvider, fdsUserEligibilityCache, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasUserEligibilityRepositoryImpl m265get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (DisneyMagicAccessAuthProvider) this.guestSwidProvider.get(), (FdsUserEligibilityCache) this.userEligibilityCacheProvider.get(), (o) this.crashHelperProvider.get());
    }
}
