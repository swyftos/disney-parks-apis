package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager;
import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesUIModule_ProvideProfileManagerFactory implements e<ProfileManager> {
    private final j<ProfileManagerImpl> managerImplProvider;
    private final TicketSalesUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketSalesUIModule_ProvideProfileManagerFactory(TicketSalesUIModule ticketSalesUIModule, j<ProxyFactory> jVar, j<ProfileManagerImpl> jVar2) {
        this.module = ticketSalesUIModule;
        this.proxyFactoryProvider = jVar;
        this.managerImplProvider = jVar2;
    }

    public static TicketSalesUIModule_ProvideProfileManagerFactory create(TicketSalesUIModule ticketSalesUIModule, j<ProxyFactory> jVar, j<ProfileManagerImpl> jVar2) {
        return new TicketSalesUIModule_ProvideProfileManagerFactory(ticketSalesUIModule, jVar, jVar2);
    }

    public static ProfileManager provideProfileManager(TicketSalesUIModule ticketSalesUIModule, ProxyFactory proxyFactory, ProfileManagerImpl profileManagerImpl) {
        return (ProfileManager) i.e(ticketSalesUIModule.provideProfileManager(proxyFactory, profileManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManager m236get() {
        return provideProfileManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ProfileManagerImpl) this.managerImplProvider.get());
    }
}
