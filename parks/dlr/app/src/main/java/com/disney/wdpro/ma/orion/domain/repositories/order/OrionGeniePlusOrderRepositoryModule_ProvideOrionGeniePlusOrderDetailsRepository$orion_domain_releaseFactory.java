package com.disney.wdpro.ma.orion.domain.repositories.order;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.order.mapper.OrionGeniePlusOrderDetailsMapper;
import com.disney.wdpro.ma.orion.domain.repositories.order.mapper.OrionGeniePlusV2CheckoutResponseMapper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusOrderRepositoryModule_ProvideOrionGeniePlusOrderDetailsRepository$orion_domain_releaseFactory implements e<OrionGeniePlusOrderRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<OrionGeniePlusV2CheckoutResponseMapper> checkoutMapperProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGeniePlusOrderDetailsMapper> mapperProvider;
    private final OrionGeniePlusOrderRepositoryModule module;

    private OrionGeniePlusOrderRepositoryModule_ProvideOrionGeniePlusOrderDetailsRepository$orion_domain_releaseFactory(OrionGeniePlusOrderRepositoryModule orionGeniePlusOrderRepositoryModule, j<OrionVASEaApiClient> jVar, j<o> jVar2, j<OrionGeniePlusOrderDetailsMapper> jVar3, j<OrionGeniePlusV2CheckoutResponseMapper> jVar4) {
        this.module = orionGeniePlusOrderRepositoryModule;
        this.apiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapperProvider = jVar3;
        this.checkoutMapperProvider = jVar4;
    }

    public static OrionGeniePlusOrderRepositoryModule_ProvideOrionGeniePlusOrderDetailsRepository$orion_domain_releaseFactory create(OrionGeniePlusOrderRepositoryModule orionGeniePlusOrderRepositoryModule, j<OrionVASEaApiClient> jVar, j<o> jVar2, j<OrionGeniePlusOrderDetailsMapper> jVar3, j<OrionGeniePlusV2CheckoutResponseMapper> jVar4) {
        return new OrionGeniePlusOrderRepositoryModule_ProvideOrionGeniePlusOrderDetailsRepository$orion_domain_releaseFactory(orionGeniePlusOrderRepositoryModule, jVar, jVar2, jVar3, jVar4);
    }

    public static OrionGeniePlusOrderRepositoryImpl provideOrionGeniePlusOrderDetailsRepository$orion_domain_release(OrionGeniePlusOrderRepositoryModule orionGeniePlusOrderRepositoryModule, OrionVASEaApiClient orionVASEaApiClient, o oVar, OrionGeniePlusOrderDetailsMapper orionGeniePlusOrderDetailsMapper, OrionGeniePlusV2CheckoutResponseMapper orionGeniePlusV2CheckoutResponseMapper) {
        return (OrionGeniePlusOrderRepositoryImpl) i.e(orionGeniePlusOrderRepositoryModule.provideOrionGeniePlusOrderDetailsRepository$orion_domain_release(orionVASEaApiClient, oVar, orionGeniePlusOrderDetailsMapper, orionGeniePlusV2CheckoutResponseMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusOrderRepositoryImpl m65get() {
        return provideOrionGeniePlusOrderDetailsRepository$orion_domain_release(this.module, (OrionVASEaApiClient) this.apiClientProvider.get(), (o) this.crashHelperProvider.get(), (OrionGeniePlusOrderDetailsMapper) this.mapperProvider.get(), (OrionGeniePlusV2CheckoutResponseMapper) this.checkoutMapperProvider.get());
    }
}
