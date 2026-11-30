package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentServicesModule_ProvideIndividualResource$orion_payments_releaseFactory implements e<IndividualsResource> {
    private final OrionOneClickPaymentServicesModule module;
    private final j<OrionVASEaApiClient> vasEaApiClientProvider;

    private OrionOneClickPaymentServicesModule_ProvideIndividualResource$orion_payments_releaseFactory(OrionOneClickPaymentServicesModule orionOneClickPaymentServicesModule, j<OrionVASEaApiClient> jVar) {
        this.module = orionOneClickPaymentServicesModule;
        this.vasEaApiClientProvider = jVar;
    }

    public static OrionOneClickPaymentServicesModule_ProvideIndividualResource$orion_payments_releaseFactory create(OrionOneClickPaymentServicesModule orionOneClickPaymentServicesModule, j<OrionVASEaApiClient> jVar) {
        return new OrionOneClickPaymentServicesModule_ProvideIndividualResource$orion_payments_releaseFactory(orionOneClickPaymentServicesModule, jVar);
    }

    public static IndividualsResource provideIndividualResource$orion_payments_release(OrionOneClickPaymentServicesModule orionOneClickPaymentServicesModule, OrionVASEaApiClient orionVASEaApiClient) {
        return (IndividualsResource) i.e(orionOneClickPaymentServicesModule.provideIndividualResource$orion_payments_release(orionVASEaApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IndividualsResource m44get() {
        return provideIndividualResource$orion_payments_release(this.module, (OrionVASEaApiClient) this.vasEaApiClientProvider.get());
    }
}
