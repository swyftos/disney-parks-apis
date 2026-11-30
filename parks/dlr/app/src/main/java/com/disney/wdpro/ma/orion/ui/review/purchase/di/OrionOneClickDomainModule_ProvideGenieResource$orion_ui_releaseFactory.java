package com.disney.wdpro.ma.orion.ui.review.purchase.di;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOneClickDomainModule_ProvideGenieResource$orion_ui_releaseFactory implements e<GenieResource> {
    private final OrionOneClickDomainModule module;
    private final j<OrionVASEaApiClient> vasEaApiClientProvider;

    private OrionOneClickDomainModule_ProvideGenieResource$orion_ui_releaseFactory(OrionOneClickDomainModule orionOneClickDomainModule, j<OrionVASEaApiClient> jVar) {
        this.module = orionOneClickDomainModule;
        this.vasEaApiClientProvider = jVar;
    }

    public static OrionOneClickDomainModule_ProvideGenieResource$orion_ui_releaseFactory create(OrionOneClickDomainModule orionOneClickDomainModule, j<OrionVASEaApiClient> jVar) {
        return new OrionOneClickDomainModule_ProvideGenieResource$orion_ui_releaseFactory(orionOneClickDomainModule, jVar);
    }

    public static GenieResource provideGenieResource$orion_ui_release(OrionOneClickDomainModule orionOneClickDomainModule, OrionVASEaApiClient orionVASEaApiClient) {
        return (GenieResource) i.e(orionOneClickDomainModule.provideGenieResource$orion_ui_release(orionVASEaApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieResource m844get() {
        return provideGenieResource$orion_ui_release(this.module, (OrionVASEaApiClient) this.vasEaApiClientProvider.get());
    }
}
