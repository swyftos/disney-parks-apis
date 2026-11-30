package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.ma.das.domain.repositories.availability.mapper.FdsAvailabilityResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FdsExperienceAvailabilityRepositoryImpl_Factory implements e<FdsExperienceAvailabilityRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<DisneyMagicAccessAuthProvider> guestSwidProvider;
    private final j<FdsAvailabilityResponseMapper> responseMapperProvider;

    private FdsExperienceAvailabilityRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<DisneyMagicAccessAuthProvider> jVar2, j<FdsAvailabilityResponseMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.guestSwidProvider = jVar2;
        this.responseMapperProvider = jVar3;
    }

    public static FdsExperienceAvailabilityRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<DisneyMagicAccessAuthProvider> jVar2, j<FdsAvailabilityResponseMapper> jVar3) {
        return new FdsExperienceAvailabilityRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static FdsExperienceAvailabilityRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, FdsAvailabilityResponseMapper fdsAvailabilityResponseMapper) {
        return new FdsExperienceAvailabilityRepositoryImpl(dasVasApiClient, disneyMagicAccessAuthProvider, fdsAvailabilityResponseMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsExperienceAvailabilityRepositoryImpl m256get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (DisneyMagicAccessAuthProvider) this.guestSwidProvider.get(), (FdsAvailabilityResponseMapper) this.responseMapperProvider.get());
    }
}
