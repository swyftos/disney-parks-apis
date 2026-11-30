package com.disney.wdpro.ma.das.domain.repositories.party;

import com.disney.wdpro.ma.das.domain.repositories.party.mapper.PartyResponseToDasPrimaryPartyListMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import dl0.e;
import dl0.j;
import nx.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPartyRepositoryImpl_Factory implements e<DasPartyRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<b> guestSwidProvider;
    private final j<PartyResponseToDasPrimaryPartyListMapper> responseMapperProvider;

    private DasPartyRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<b> jVar2, j<PartyResponseToDasPrimaryPartyListMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.guestSwidProvider = jVar2;
        this.responseMapperProvider = jVar3;
    }

    public static DasPartyRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<b> jVar2, j<PartyResponseToDasPrimaryPartyListMapper> jVar3) {
        return new DasPartyRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DasPartyRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, b bVar, PartyResponseToDasPrimaryPartyListMapper partyResponseToDasPrimaryPartyListMapper) {
        return new DasPartyRepositoryImpl(dasVasApiClient, bVar, partyResponseToDasPrimaryPartyListMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPartyRepositoryImpl m29get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (b) this.guestSwidProvider.get(), (PartyResponseToDasPrimaryPartyListMapper) this.responseMapperProvider.get());
    }
}
