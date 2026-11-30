package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.ma.das.domain.repositories.availability.mapper.SingleExperienceAvailabilityResponseForGuestsMapper;
import com.disney.wdpro.ma.das.domain.repositories.availability.mapper.SingleExperienceAvailabilityResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasSingleExperienceAvailabilityRepositoryImpl_Factory implements e<DasSingleExperienceAvailabilityRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<SingleExperienceAvailabilityResponseForGuestsMapper> responseForGuestsMapperProvider;
    private final j<SingleExperienceAvailabilityResponseMapper> responseMapperProvider;

    private DasSingleExperienceAvailabilityRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<SingleExperienceAvailabilityResponseMapper> jVar2, j<SingleExperienceAvailabilityResponseForGuestsMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.responseMapperProvider = jVar2;
        this.responseForGuestsMapperProvider = jVar3;
    }

    public static DasSingleExperienceAvailabilityRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<SingleExperienceAvailabilityResponseMapper> jVar2, j<SingleExperienceAvailabilityResponseForGuestsMapper> jVar3) {
        return new DasSingleExperienceAvailabilityRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DasSingleExperienceAvailabilityRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, SingleExperienceAvailabilityResponseMapper singleExperienceAvailabilityResponseMapper, SingleExperienceAvailabilityResponseForGuestsMapper singleExperienceAvailabilityResponseForGuestsMapper) {
        return new DasSingleExperienceAvailabilityRepositoryImpl(dasVasApiClient, singleExperienceAvailabilityResponseMapper, singleExperienceAvailabilityResponseForGuestsMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasSingleExperienceAvailabilityRepositoryImpl m7get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (SingleExperienceAvailabilityResponseMapper) this.responseMapperProvider.get(), (SingleExperienceAvailabilityResponseForGuestsMapper) this.responseForGuestsMapperProvider.get());
    }
}
