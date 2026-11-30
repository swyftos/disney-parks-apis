package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.manager.CMSTicketSalesManager;
import com.disney.wdpro.base_sales_ui_lib.model.cms.CMSTicketSalesManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesUIModule_ProvideCMSTicketSalesManagerFactory implements e<CMSTicketSalesManager> {
    private final j<CMSTicketSalesManagerImpl> cmsManagerImplProvider;
    private final TicketSalesUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketSalesUIModule_ProvideCMSTicketSalesManagerFactory(TicketSalesUIModule ticketSalesUIModule, j<ProxyFactory> jVar, j<CMSTicketSalesManagerImpl> jVar2) {
        this.module = ticketSalesUIModule;
        this.proxyFactoryProvider = jVar;
        this.cmsManagerImplProvider = jVar2;
    }

    public static TicketSalesUIModule_ProvideCMSTicketSalesManagerFactory create(TicketSalesUIModule ticketSalesUIModule, j<ProxyFactory> jVar, j<CMSTicketSalesManagerImpl> jVar2) {
        return new TicketSalesUIModule_ProvideCMSTicketSalesManagerFactory(ticketSalesUIModule, jVar, jVar2);
    }

    public static CMSTicketSalesManager provideCMSTicketSalesManager(TicketSalesUIModule ticketSalesUIModule, ProxyFactory proxyFactory, CMSTicketSalesManagerImpl cMSTicketSalesManagerImpl) {
        return (CMSTicketSalesManager) i.e(ticketSalesUIModule.provideCMSTicketSalesManager(proxyFactory, cMSTicketSalesManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CMSTicketSalesManager m234get() {
        return provideCMSTicketSalesManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CMSTicketSalesManagerImpl) this.cmsManagerImplProvider.get());
    }
}
