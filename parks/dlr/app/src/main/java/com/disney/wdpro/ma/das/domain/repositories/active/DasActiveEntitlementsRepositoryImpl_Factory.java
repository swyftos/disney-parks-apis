package com.disney.wdpro.ma.das.domain.repositories.active;

import com.disney.wdpro.ma.das.domain.repositories.active.mapper.DasBookedEntitlementsResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasActiveEntitlementsRepositoryImpl_Factory implements e<DasActiveEntitlementsRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<DisneyMagicAccessAuthProvider> guestSwidProvider;
    private final j<DasBookedEntitlementsResponseMapper> responseMapperProvider;

    private DasActiveEntitlementsRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<DisneyMagicAccessAuthProvider> jVar2, j<DasBookedEntitlementsResponseMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.guestSwidProvider = jVar2;
        this.responseMapperProvider = jVar3;
    }

    public static DasActiveEntitlementsRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<DisneyMagicAccessAuthProvider> jVar2, j<DasBookedEntitlementsResponseMapper> jVar3) {
        return new DasActiveEntitlementsRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DasActiveEntitlementsRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, DasBookedEntitlementsResponseMapper dasBookedEntitlementsResponseMapper) {
        return new DasActiveEntitlementsRepositoryImpl(dasVasApiClient, disneyMagicAccessAuthProvider, dasBookedEntitlementsResponseMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasActiveEntitlementsRepositoryImpl m250get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (DisneyMagicAccessAuthProvider) this.guestSwidProvider.get(), (DasBookedEntitlementsResponseMapper) this.responseMapperProvider.get());
    }
}
