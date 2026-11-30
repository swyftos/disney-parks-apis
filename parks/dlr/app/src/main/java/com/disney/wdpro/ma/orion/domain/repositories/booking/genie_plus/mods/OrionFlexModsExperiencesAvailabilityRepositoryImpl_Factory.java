package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexModsExperiencesAvailabilityRepositoryImpl_Factory implements e<OrionFlexModsExperiencesAvailabilityRepositoryImpl> {
    private final j<OrionVASTipBoardApiClient> apiClientProvider;
    private final j<OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper> responseMapperProvider;

    private OrionFlexModsExperiencesAvailabilityRepositoryImpl_Factory(j<OrionVASTipBoardApiClient> jVar, j<OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper> jVar2) {
        this.apiClientProvider = jVar;
        this.responseMapperProvider = jVar2;
    }

    public static OrionFlexModsExperiencesAvailabilityRepositoryImpl_Factory create(j<OrionVASTipBoardApiClient> jVar, j<OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper> jVar2) {
        return new OrionFlexModsExperiencesAvailabilityRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OrionFlexModsExperiencesAvailabilityRepositoryImpl newInstance(OrionVASTipBoardApiClient orionVASTipBoardApiClient, OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper) {
        return new OrionFlexModsExperiencesAvailabilityRepositoryImpl(orionVASTipBoardApiClient, orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsExperiencesAvailabilityRepositoryImpl m10get() {
        return newInstance((OrionVASTipBoardApiClient) this.apiClientProvider.get(), (OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper) this.responseMapperProvider.get());
    }
}
