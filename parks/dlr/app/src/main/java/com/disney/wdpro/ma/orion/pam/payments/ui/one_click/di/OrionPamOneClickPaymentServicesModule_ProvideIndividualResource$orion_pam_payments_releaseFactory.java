package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentServicesModule_ProvideIndividualResource$orion_pam_payments_releaseFactory implements e<IndividualsResource> {
    private final OrionPamOneClickPaymentServicesModule module;
    private final j<OrionVASEaApiClient> vasEaApiClientProvider;

    private OrionPamOneClickPaymentServicesModule_ProvideIndividualResource$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentServicesModule orionPamOneClickPaymentServicesModule, j<OrionVASEaApiClient> jVar) {
        this.module = orionPamOneClickPaymentServicesModule;
        this.vasEaApiClientProvider = jVar;
    }

    public static OrionPamOneClickPaymentServicesModule_ProvideIndividualResource$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentServicesModule orionPamOneClickPaymentServicesModule, j<OrionVASEaApiClient> jVar) {
        return new OrionPamOneClickPaymentServicesModule_ProvideIndividualResource$orion_pam_payments_releaseFactory(orionPamOneClickPaymentServicesModule, jVar);
    }

    public static IndividualsResource provideIndividualResource$orion_pam_payments_release(OrionPamOneClickPaymentServicesModule orionPamOneClickPaymentServicesModule, OrionVASEaApiClient orionVASEaApiClient) {
        return (IndividualsResource) i.e(orionPamOneClickPaymentServicesModule.provideIndividualResource$orion_pam_payments_release(orionVASEaApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IndividualsResource m166get() {
        return provideIndividualResource$orion_pam_payments_release(this.module, (OrionVASEaApiClient) this.vasEaApiClientProvider.get());
    }
}
