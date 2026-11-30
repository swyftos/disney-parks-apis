package com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.TicketSalesHttpHeader;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ProductAssemblerApiClient_Factory implements e<ProductAssemblerApiClient> {
    private final j<o> crashHelperProvider;
    private final j<y> httpApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketSalesEnvironment> ticketSalesEnvironmentProvider;
    private final j<TicketSalesHttpHeader> ticketSalesHttpHeaderProvider;

    private ProductAssemblerApiClient_Factory(j<y> jVar, j<TicketSalesEnvironment> jVar2, j<n> jVar3, j<TicketSalesHttpHeader> jVar4, j<o> jVar5, j<RemoteConfiguration> jVar6) {
        this.httpApiClientProvider = jVar;
        this.ticketSalesEnvironmentProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.ticketSalesHttpHeaderProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.remoteConfigurationProvider = jVar6;
    }

    public static ProductAssemblerApiClient_Factory create(j<y> jVar, j<TicketSalesEnvironment> jVar2, j<n> jVar3, j<TicketSalesHttpHeader> jVar4, j<o> jVar5, j<RemoteConfiguration> jVar6) {
        return new ProductAssemblerApiClient_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static ProductAssemblerApiClient newInstance(y yVar, TicketSalesEnvironment ticketSalesEnvironment, n nVar, TicketSalesHttpHeader ticketSalesHttpHeader, o oVar, RemoteConfiguration remoteConfiguration) {
        return new ProductAssemblerApiClient(yVar, ticketSalesEnvironment, nVar, ticketSalesHttpHeader, oVar, remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductAssemblerApiClient m270get() {
        return newInstance((y) this.httpApiClientProvider.get(), (TicketSalesEnvironment) this.ticketSalesEnvironmentProvider.get(), (n) this.parkAppConfigurationProvider.get(), (TicketSalesHttpHeader) this.ticketSalesHttpHeaderProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
