package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.ma.das.domain.repositories.availability.mapper.FdsAvailabilityResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class FdsExperienceAvailabilityRepositoryImpl_Factory implements e<FdsExperienceAvailabilityRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<nx.b> guestSwidProvider;
    private final j<FdsAvailabilityResponseMapper> responseMapperProvider;

    private FdsExperienceAvailabilityRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<nx.b> jVar2, j<FdsAvailabilityResponseMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.guestSwidProvider = jVar2;
        this.responseMapperProvider = jVar3;
    }

    public static FdsExperienceAvailabilityRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<nx.b> jVar2, j<FdsAvailabilityResponseMapper> jVar3) {
        return new FdsExperienceAvailabilityRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static FdsExperienceAvailabilityRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, nx.b bVar, FdsAvailabilityResponseMapper fdsAvailabilityResponseMapper) {
        return new FdsExperienceAvailabilityRepositoryImpl(dasVasApiClient, bVar, fdsAvailabilityResponseMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsExperienceAvailabilityRepositoryImpl m10get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (nx.b) this.guestSwidProvider.get(), (FdsAvailabilityResponseMapper) this.responseMapperProvider.get());
    }
}
