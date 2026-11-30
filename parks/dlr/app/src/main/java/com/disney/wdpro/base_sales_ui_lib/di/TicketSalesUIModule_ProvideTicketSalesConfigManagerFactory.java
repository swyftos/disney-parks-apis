package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesUIModule_ProvideTicketSalesConfigManagerFactory implements e<TicketSalesConfigManager> {
    private final j<TicketSalesConfigManagerImpl> managerImplProvider;
    private final TicketSalesUIModule module;

    private TicketSalesUIModule_ProvideTicketSalesConfigManagerFactory(TicketSalesUIModule ticketSalesUIModule, j<TicketSalesConfigManagerImpl> jVar) {
        this.module = ticketSalesUIModule;
        this.managerImplProvider = jVar;
    }

    public static TicketSalesUIModule_ProvideTicketSalesConfigManagerFactory create(TicketSalesUIModule ticketSalesUIModule, j<TicketSalesConfigManagerImpl> jVar) {
        return new TicketSalesUIModule_ProvideTicketSalesConfigManagerFactory(ticketSalesUIModule, jVar);
    }

    public static TicketSalesConfigManager provideTicketSalesConfigManager(TicketSalesUIModule ticketSalesUIModule, TicketSalesConfigManagerImpl ticketSalesConfigManagerImpl) {
        return (TicketSalesConfigManager) i.e(ticketSalesUIModule.provideTicketSalesConfigManager(ticketSalesConfigManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesConfigManager m241get() {
        return provideTicketSalesConfigManager(this.module, (TicketSalesConfigManagerImpl) this.managerImplProvider.get());
    }
}
