package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionDomainModule_ProvideIndividualResource$orion_ui_releaseFactory implements e<IndividualsResource> {
    private final OrionReviewSelectionDomainModule module;
    private final j<OrionVASEaApiClient> vasEaApiClientProvider;

    private OrionReviewSelectionDomainModule_ProvideIndividualResource$orion_ui_releaseFactory(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<OrionVASEaApiClient> jVar) {
        this.module = orionReviewSelectionDomainModule;
        this.vasEaApiClientProvider = jVar;
    }

    public static OrionReviewSelectionDomainModule_ProvideIndividualResource$orion_ui_releaseFactory create(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<OrionVASEaApiClient> jVar) {
        return new OrionReviewSelectionDomainModule_ProvideIndividualResource$orion_ui_releaseFactory(orionReviewSelectionDomainModule, jVar);
    }

    public static IndividualsResource provideIndividualResource$orion_ui_release(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, OrionVASEaApiClient orionVASEaApiClient) {
        return (IndividualsResource) i.e(orionReviewSelectionDomainModule.provideIndividualResource$orion_ui_release(orionVASEaApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IndividualsResource m896get() {
        return provideIndividualResource$orion_ui_release(this.module, (OrionVASEaApiClient) this.vasEaApiClientProvider.get());
    }
}
