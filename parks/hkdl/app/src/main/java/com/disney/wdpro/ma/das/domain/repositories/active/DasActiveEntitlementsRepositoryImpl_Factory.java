package com.disney.wdpro.ma.das.domain.repositories.active;

import com.disney.wdpro.ma.das.domain.repositories.active.mapper.DasBookedEntitlementsResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import dl0.e;
import dl0.j;
import nx.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasActiveEntitlementsRepositoryImpl_Factory implements e<DasActiveEntitlementsRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<b> guestSwidProvider;
    private final j<DasBookedEntitlementsResponseMapper> responseMapperProvider;

    private DasActiveEntitlementsRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<b> jVar2, j<DasBookedEntitlementsResponseMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.guestSwidProvider = jVar2;
        this.responseMapperProvider = jVar3;
    }

    public static DasActiveEntitlementsRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<b> jVar2, j<DasBookedEntitlementsResponseMapper> jVar3) {
        return new DasActiveEntitlementsRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DasActiveEntitlementsRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, b bVar, DasBookedEntitlementsResponseMapper dasBookedEntitlementsResponseMapper) {
        return new DasActiveEntitlementsRepositoryImpl(dasVasApiClient, bVar, dasBookedEntitlementsResponseMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasActiveEntitlementsRepositoryImpl m4get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (b) this.guestSwidProvider.get(), (DasBookedEntitlementsResponseMapper) this.responseMapperProvider.get());
    }
}
