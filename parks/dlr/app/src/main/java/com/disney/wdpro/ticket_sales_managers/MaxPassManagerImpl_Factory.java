package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class MaxPassManagerImpl_Factory implements e<MaxPassManagerImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<ProductAssemblerApiClient> productAssemblerApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private MaxPassManagerImpl_Factory(j<ProductAssemblerApiClient> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.productAssemblerApiClientProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static MaxPassManagerImpl_Factory create(j<ProductAssemblerApiClient> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new MaxPassManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MaxPassManagerImpl newInstance(ProductAssemblerApiClient productAssemblerApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new MaxPassManagerImpl(productAssemblerApiClient, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaxPassManagerImpl m7get() {
        return newInstance((ProductAssemblerApiClient) this.productAssemblerApiClientProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
