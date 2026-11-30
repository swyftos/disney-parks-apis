package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketSalesFragmentDataManagerImpl_Factory implements e<TicketSalesFragmentDataManagerImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<o> crashHelperProvider;
    private final j<ProductAssemblerApiClient> productAssemblerApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ResidentOffersDataFactory> residentOffersDataFactoryProvider;

    private TicketSalesFragmentDataManagerImpl_Factory(j<ProductAssemblerApiClient> jVar, j<o> jVar2, j<RemoteConfiguration> jVar3, j<com.disney.wdpro.commons.utils.a> jVar4, j<ResidentOffersDataFactory> jVar5) {
        this.productAssemblerApiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.remoteConfigurationProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
        this.residentOffersDataFactoryProvider = jVar5;
    }

    public static TicketSalesFragmentDataManagerImpl_Factory create(j<ProductAssemblerApiClient> jVar, j<o> jVar2, j<RemoteConfiguration> jVar3, j<com.disney.wdpro.commons.utils.a> jVar4, j<ResidentOffersDataFactory> jVar5) {
        return new TicketSalesFragmentDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static TicketSalesFragmentDataManagerImpl newInstance(ProductAssemblerApiClient productAssemblerApiClient, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ResidentOffersDataFactory residentOffersDataFactory) {
        return new TicketSalesFragmentDataManagerImpl(productAssemblerApiClient, oVar, remoteConfiguration, aVar, residentOffersDataFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesFragmentDataManagerImpl m12get() {
        return newInstance((ProductAssemblerApiClient) this.productAssemblerApiClientProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (ResidentOffersDataFactory) this.residentOffersDataFactoryProvider.get());
    }
}
