package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionDomainModule_ProvideGenieResource$orion_ui_releaseFactory implements e<GenieResource> {
    private final OrionReviewSelectionDomainModule module;
    private final j<OrionVASEaApiClient> vasEaApiClientProvider;

    private OrionReviewSelectionDomainModule_ProvideGenieResource$orion_ui_releaseFactory(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<OrionVASEaApiClient> jVar) {
        this.module = orionReviewSelectionDomainModule;
        this.vasEaApiClientProvider = jVar;
    }

    public static OrionReviewSelectionDomainModule_ProvideGenieResource$orion_ui_releaseFactory create(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<OrionVASEaApiClient> jVar) {
        return new OrionReviewSelectionDomainModule_ProvideGenieResource$orion_ui_releaseFactory(orionReviewSelectionDomainModule, jVar);
    }

    public static GenieResource provideGenieResource$orion_ui_release(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, OrionVASEaApiClient orionVASEaApiClient) {
        return (GenieResource) i.e(orionReviewSelectionDomainModule.provideGenieResource$orion_ui_release(orionVASEaApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieResource m894get() {
        return provideGenieResource$orion_ui_release(this.module, (OrionVASEaApiClient) this.vasEaApiClientProvider.get());
    }
}
