package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper.ParkAvailabilityResponseToOrionParksMapper;
import com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionTipBoardParksAvailabilityRepositoryImpl_Factory implements e<OrionTipBoardParksAvailabilityRepositoryImpl> {
    private final j<OrionVASTipBoardApiClient> apiClientProvider;
    private final j<f> authenticationManagerProvider;
    private final j<OrionParkSelectionPreferenceHelper> parkSelectionHelperProvider;
    private final j<ParkAvailabilityResponseToOrionParksMapper> responseMapperProvider;

    private OrionTipBoardParksAvailabilityRepositoryImpl_Factory(j<OrionVASTipBoardApiClient> jVar, j<f> jVar2, j<ParkAvailabilityResponseToOrionParksMapper> jVar3, j<OrionParkSelectionPreferenceHelper> jVar4) {
        this.apiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.responseMapperProvider = jVar3;
        this.parkSelectionHelperProvider = jVar4;
    }

    public static OrionTipBoardParksAvailabilityRepositoryImpl_Factory create(j<OrionVASTipBoardApiClient> jVar, j<f> jVar2, j<ParkAvailabilityResponseToOrionParksMapper> jVar3, j<OrionParkSelectionPreferenceHelper> jVar4) {
        return new OrionTipBoardParksAvailabilityRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionTipBoardParksAvailabilityRepositoryImpl newInstance(OrionVASTipBoardApiClient orionVASTipBoardApiClient, f fVar, ParkAvailabilityResponseToOrionParksMapper parkAvailabilityResponseToOrionParksMapper, OrionParkSelectionPreferenceHelper orionParkSelectionPreferenceHelper) {
        return new OrionTipBoardParksAvailabilityRepositoryImpl(orionVASTipBoardApiClient, fVar, parkAvailabilityResponseToOrionParksMapper, orionParkSelectionPreferenceHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardParksAvailabilityRepositoryImpl m100get() {
        return newInstance((OrionVASTipBoardApiClient) this.apiClientProvider.get(), (f) this.authenticationManagerProvider.get(), (ParkAvailabilityResponseToOrionParksMapper) this.responseMapperProvider.get(), (OrionParkSelectionPreferenceHelper) this.parkSelectionHelperProvider.get());
    }
}
