package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesAboutFragmentDataManager;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesAboutFragmentDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesUIModule_ProvideTicketSalesAboutFragmentManagerFactory implements e<TicketSalesAboutFragmentDataManager> {
    private final TicketSalesUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<TicketSalesAboutFragmentDataManagerImpl> ticketSalesAboutFragmentManagerProvider;

    private TicketSalesUIModule_ProvideTicketSalesAboutFragmentManagerFactory(TicketSalesUIModule ticketSalesUIModule, j<ProxyFactory> jVar, j<TicketSalesAboutFragmentDataManagerImpl> jVar2) {
        this.module = ticketSalesUIModule;
        this.proxyFactoryProvider = jVar;
        this.ticketSalesAboutFragmentManagerProvider = jVar2;
    }

    public static TicketSalesUIModule_ProvideTicketSalesAboutFragmentManagerFactory create(TicketSalesUIModule ticketSalesUIModule, j<ProxyFactory> jVar, j<TicketSalesAboutFragmentDataManagerImpl> jVar2) {
        return new TicketSalesUIModule_ProvideTicketSalesAboutFragmentManagerFactory(ticketSalesUIModule, jVar, jVar2);
    }

    public static TicketSalesAboutFragmentDataManager provideTicketSalesAboutFragmentManager(TicketSalesUIModule ticketSalesUIModule, ProxyFactory proxyFactory, TicketSalesAboutFragmentDataManagerImpl ticketSalesAboutFragmentDataManagerImpl) {
        return (TicketSalesAboutFragmentDataManager) i.e(ticketSalesUIModule.provideTicketSalesAboutFragmentManager(proxyFactory, ticketSalesAboutFragmentDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesAboutFragmentDataManager m239get() {
        return provideTicketSalesAboutFragmentManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (TicketSalesAboutFragmentDataManagerImpl) this.ticketSalesAboutFragmentManagerProvider.get());
    }
}
