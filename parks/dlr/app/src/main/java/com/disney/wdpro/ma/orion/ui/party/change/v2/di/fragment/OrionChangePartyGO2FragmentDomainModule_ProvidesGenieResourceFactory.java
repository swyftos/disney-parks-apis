package com.disney.wdpro.ma.orion.ui.party.change.v2.di.fragment;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyGO2FragmentDomainModule_ProvidesGenieResourceFactory implements e<GenieResource> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final OrionChangePartyGO2FragmentDomainModule module;

    private OrionChangePartyGO2FragmentDomainModule_ProvidesGenieResourceFactory(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, j<OrionVASEaApiClient> jVar) {
        this.module = orionChangePartyGO2FragmentDomainModule;
        this.apiClientProvider = jVar;
    }

    public static OrionChangePartyGO2FragmentDomainModule_ProvidesGenieResourceFactory create(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, j<OrionVASEaApiClient> jVar) {
        return new OrionChangePartyGO2FragmentDomainModule_ProvidesGenieResourceFactory(orionChangePartyGO2FragmentDomainModule, jVar);
    }

    public static GenieResource providesGenieResource(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, OrionVASEaApiClient orionVASEaApiClient) {
        return (GenieResource) i.e(orionChangePartyGO2FragmentDomainModule.providesGenieResource(orionVASEaApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieResource m639get() {
        return providesGenieResource(this.module, (OrionVASEaApiClient) this.apiClientProvider.get());
    }
}
