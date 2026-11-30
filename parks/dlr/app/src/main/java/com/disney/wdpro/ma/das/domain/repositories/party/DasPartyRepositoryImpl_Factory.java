package com.disney.wdpro.ma.das.domain.repositories.party;

import com.disney.wdpro.ma.das.domain.repositories.party.mapper.PartyResponseToDasPrimaryPartyListMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasPartyRepositoryImpl_Factory implements e<DasPartyRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<DisneyMagicAccessAuthProvider> guestSwidProvider;
    private final j<PartyResponseToDasPrimaryPartyListMapper> responseMapperProvider;

    private DasPartyRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<DisneyMagicAccessAuthProvider> jVar2, j<PartyResponseToDasPrimaryPartyListMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.guestSwidProvider = jVar2;
        this.responseMapperProvider = jVar3;
    }

    public static DasPartyRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<DisneyMagicAccessAuthProvider> jVar2, j<PartyResponseToDasPrimaryPartyListMapper> jVar3) {
        return new DasPartyRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DasPartyRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, PartyResponseToDasPrimaryPartyListMapper partyResponseToDasPrimaryPartyListMapper) {
        return new DasPartyRepositoryImpl(dasVasApiClient, disneyMagicAccessAuthProvider, partyResponseToDasPrimaryPartyListMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPartyRepositoryImpl m275get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (DisneyMagicAccessAuthProvider) this.guestSwidProvider.get(), (PartyResponseToDasPrimaryPartyListMapper) this.responseMapperProvider.get());
    }
}
