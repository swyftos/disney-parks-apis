package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesAboutFragmentDataManagerImpl_Factory implements tk0.e<TicketSalesAboutFragmentDataManagerImpl> {
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<ProductAssemblerApiClient> productAssemblerApiClientProvider;

    private TicketSalesAboutFragmentDataManagerImpl_Factory(tk0.j<ProductAssemblerApiClient> jVar, tk0.j<o> jVar2) {
        this.productAssemblerApiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static TicketSalesAboutFragmentDataManagerImpl_Factory create(tk0.j<ProductAssemblerApiClient> jVar, tk0.j<o> jVar2) {
        return new TicketSalesAboutFragmentDataManagerImpl_Factory(jVar, jVar2);
    }

    public static TicketSalesAboutFragmentDataManagerImpl newInstance(ProductAssemblerApiClient productAssemblerApiClient, o oVar) {
        return new TicketSalesAboutFragmentDataManagerImpl(productAssemblerApiClient, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesAboutFragmentDataManagerImpl m249get() {
        return newInstance((ProductAssemblerApiClient) this.productAssemblerApiClientProvider.get(), (o) this.crashHelperProvider.get());
    }
}
