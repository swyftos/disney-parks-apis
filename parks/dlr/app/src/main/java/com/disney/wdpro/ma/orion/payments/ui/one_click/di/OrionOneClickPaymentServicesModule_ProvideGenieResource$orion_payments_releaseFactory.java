package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentServicesModule_ProvideGenieResource$orion_payments_releaseFactory implements e<GenieResource> {
    private final OrionOneClickPaymentServicesModule module;
    private final j<OrionVASEaApiClient> vasEaApiClientProvider;

    private OrionOneClickPaymentServicesModule_ProvideGenieResource$orion_payments_releaseFactory(OrionOneClickPaymentServicesModule orionOneClickPaymentServicesModule, j<OrionVASEaApiClient> jVar) {
        this.module = orionOneClickPaymentServicesModule;
        this.vasEaApiClientProvider = jVar;
    }

    public static OrionOneClickPaymentServicesModule_ProvideGenieResource$orion_payments_releaseFactory create(OrionOneClickPaymentServicesModule orionOneClickPaymentServicesModule, j<OrionVASEaApiClient> jVar) {
        return new OrionOneClickPaymentServicesModule_ProvideGenieResource$orion_payments_releaseFactory(orionOneClickPaymentServicesModule, jVar);
    }

    public static GenieResource provideGenieResource$orion_payments_release(OrionOneClickPaymentServicesModule orionOneClickPaymentServicesModule, OrionVASEaApiClient orionVASEaApiClient) {
        return (GenieResource) i.e(orionOneClickPaymentServicesModule.provideGenieResource$orion_payments_release(orionVASEaApiClient));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieResource m43get() {
        return provideGenieResource$orion_payments_release(this.module, (OrionVASEaApiClient) this.vasEaApiClientProvider.get());
    }
}
