package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;

/* JADX INFO: loaded from: classes34.dex */
public final class TicketSalesAboutFragmentDataManagerImpl_Factory implements jm0.e<TicketSalesAboutFragmentDataManagerImpl> {
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<ProductAssemblerApiClient> productAssemblerApiClientProvider;

    private TicketSalesAboutFragmentDataManagerImpl_Factory(jm0.j<ProductAssemblerApiClient> jVar, jm0.j<o> jVar2) {
        this.productAssemblerApiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static TicketSalesAboutFragmentDataManagerImpl_Factory create(jm0.j<ProductAssemblerApiClient> jVar, jm0.j<o> jVar2) {
        return new TicketSalesAboutFragmentDataManagerImpl_Factory(jVar, jVar2);
    }

    public static TicketSalesAboutFragmentDataManagerImpl newInstance(ProductAssemblerApiClient productAssemblerApiClient, o oVar) {
        return new TicketSalesAboutFragmentDataManagerImpl(productAssemblerApiClient, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesAboutFragmentDataManagerImpl m19get() {
        return newInstance((ProductAssemblerApiClient) this.productAssemblerApiClientProvider.get(), (o) this.crashHelperProvider.get());
    }
}
