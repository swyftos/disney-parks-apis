package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideTicketModsUpgradesDataManagerFactory implements e<TicketModsUpgradesDataManager> {
    private final TicketCommerceUIModule module;
    private final j<TicketModsUpgradesDataManagerImpl> ticketUpgradesDataManagerProvider;

    private TicketCommerceUIModule_ProvideTicketModsUpgradesDataManagerFactory(TicketCommerceUIModule ticketCommerceUIModule, j<TicketModsUpgradesDataManagerImpl> jVar) {
        this.module = ticketCommerceUIModule;
        this.ticketUpgradesDataManagerProvider = jVar;
    }

    public static TicketCommerceUIModule_ProvideTicketModsUpgradesDataManagerFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<TicketModsUpgradesDataManagerImpl> jVar) {
        return new TicketCommerceUIModule_ProvideTicketModsUpgradesDataManagerFactory(ticketCommerceUIModule, jVar);
    }

    public static TicketModsUpgradesDataManager provideTicketModsUpgradesDataManager(TicketCommerceUIModule ticketCommerceUIModule, TicketModsUpgradesDataManagerImpl ticketModsUpgradesDataManagerImpl) {
        return (TicketModsUpgradesDataManager) i.e(ticketCommerceUIModule.provideTicketModsUpgradesDataManager(ticketModsUpgradesDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketModsUpgradesDataManager m26get() {
        return provideTicketModsUpgradesDataManager(this.module, (TicketModsUpgradesDataManagerImpl) this.ticketUpgradesDataManagerProvider.get());
    }
}
